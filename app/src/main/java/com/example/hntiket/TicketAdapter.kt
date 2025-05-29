package com.example.hntiket

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TicketAdapter(
    private val ticketList: MutableList<Ticket>,
    private val onDeleteClick: (Ticket) -> Unit
) : RecyclerView.Adapter<TicketAdapter.TicketViewHolder>() {

    inner class TicketViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ticketId: TextView = itemView.findViewById(R.id.ticketId)
        val ticketName: TextView = itemView.findViewById(R.id.ticketName)
        val ticketTitle: TextView = itemView.findViewById(R.id.ticketTitle)
        val deleteButton: Button = itemView.findViewById(R.id.deleteButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TicketViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ticket, parent, false)
        return TicketViewHolder(view)
    }

    override fun onBindViewHolder(holder: TicketViewHolder, position: Int) {
        val ticket = ticketList[position]
        holder.ticketId.text = "ID: ${ticket.id}"
        holder.ticketName.text = ticket.name
        holder.ticketTitle.text = ticket.title

        holder.deleteButton.setOnClickListener {
            val context = holder.itemView.context

            val builder = AlertDialog.Builder(context)
            builder.setTitle("Confirmation")
            builder.setMessage("Are you sure you want to cancel this ticket?")
            builder.setPositiveButton("Yes") { dialog, _ ->
                onDeleteClick(ticket)
                dialog.dismiss()
            }
            builder.setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }
            builder.create().show()
        }
    }


    override fun getItemCount() = ticketList.size

    fun removeTicket(ticket: Ticket) {
        val position = ticketList.indexOf(ticket)
        if (position != -1) {
            ticketList.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}