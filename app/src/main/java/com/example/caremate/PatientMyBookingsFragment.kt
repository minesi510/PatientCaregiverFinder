package com.example.caremate

// FIX: Corrected all imports to use the com.example.caremate package
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.adapters.BookingAdapterPatient
import com.example.caremate.models.BookingStatus
import com.example.caremate.models.PatientBooking

class PatientMyBookingsFragment : Fragment() {

     override fun onCreateView(
         inflater: LayoutInflater, container: ViewGroup?,
     savedInstanceState: Bundle?
     ): View? {
         // Ensure R.layout.fragment_my_bookings exists
         return inflater.inflate(R.layout.fragment_my_bookings_patient, container, false)
         }

     override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
         super.onViewCreated(view, savedInstanceState)
         val recyclerView: RecyclerView = view.findViewById(R.id.bookings_recycler_view)
         recyclerView.layoutManager = LinearLayoutManager(context)

         // 1. Mock Data (This would come from your backend/ViewModel in a real app)
         val mockBookings = getMockBookings()

         // 2. Initialize Adapter and set up click handling
         // FIX: Corrected the typo in the lambda parameter name to a concise 'booking' and used it consistently.
         // ... inside onViewCreated ...

         val adapter = BookingAdapterPatient(requireContext(), mockBookings, ::handleBookingAction)


         recyclerView.adapter = adapter
         }

     // Example function to handle the button clicks
     private fun handleBookingAction(booking: PatientBooking, action: BookingAdapterPatient.ActionType) {
         when (action) {
             BookingAdapterPatient.ActionType.CHAT -> {
             // Navigate to the Chat screen, passing the booking ID
             Toast.makeText(context, "Navigating to chat with ${booking.caregiverName}", Toast.LENGTH_SHORT).show()
             // Example Navigation: findNavController().navigate(R.id.action_myBookingsFragment_to_chatFragment, bundle)
             }
             BookingAdapterPatient.ActionType.END_EXTEND -> {
             // Show a dialog to confirm End or prompt for Extend
             Toast.makeText(context, "Showing End/Extend options for ${booking.caregiverName}", Toast.LENGTH_SHORT).show()
             }
             }
         }

     // Placeholder function for mock data
     private fun getMockBookings(): List<PatientBooking> {
         return listOf(
         PatientBooking("B001", "Dr. Jane Foster", "555 Oak St", "Today, 10:00 AM", BookingStatus.ONGOING),
         PatientBooking("B002", "Alex Sharma", "Your Home", "Tomorrow, 9:00 AM", BookingStatus.ACCEPTED),
         PatientBooking("B003", "Maria Gomez", "22 Elm Rd", "Yesterday, 3:00 PM", BookingStatus.COMPLETED),
         PatientBooking("B004", "Tom Hiddles", "78 Pine Ave", "Next Week, 1:00 PM", BookingStatus.PENDING)
         )
         }
}
