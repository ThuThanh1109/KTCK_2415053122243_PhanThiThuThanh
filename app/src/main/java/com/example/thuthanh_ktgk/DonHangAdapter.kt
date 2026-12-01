
package com.example.thuthanh_ktgk

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DonHangAdapter(
    private val ds: List<DonHang>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.ViewHolder>() {

    class ViewHolder(v: View) :
        RecyclerView.ViewHolder(v) {

        val maTen: TextView =
            v.findViewById(R.id.txtMaTen)

        val soLuongTien: TextView =
            v.findViewById(R.id.txtSoLuongTien)

        val phanLoai: TextView =
            v.findViewById(R.id.txtPhanLoai)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_don_hang, parent, false)
        return ViewHolder(v)
    }

    override fun getItemCount(): Int = ds.size

    override fun onBindViewHolder(
        holder: ViewHolder, position: Int
    ) {
        val d = ds[position]

        holder.maTen.text =
            "${d.maDon_2243} - ${d.tenKhach_2243}"

        holder.soLuongTien.text =
            "${d.soLuong_2243} ly - ${d.soLuong_2243 * 10000}đ"

        holder.phanLoai.text =
            "${d.tenVietTat_2243} - ${d.nhomDon_2243}"

        holder.itemView.setOnClickListener {
            onClick(d.maDon_2243)
        }
    }
}
