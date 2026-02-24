package com.example.islami.home.tabs.quran

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.islami.databinding.ItemChapterBinding
import com.example.islami.model.chapter

class ChaptersAdapter (val chapters : List<chapter>): RecyclerView.Adapter<ChaptersAdapter.ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val itemBinding= ItemChapterBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewHolder(itemBinding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val chapter = chapters[position]
        holder.itemBinding.englishTitleTv.text=chapter.titleEn
        holder.itemBinding.arabicTitleTv.text=chapter.titleAr
        holder.itemBinding.versesNumber.text=chapter.versesNuber
        holder.itemBinding.versesTv.text="${chapter.index+1}"
    }

    override fun getItemCount(): Int {
        return chapters.size
    }

    class ViewHolder(val itemBinding: ItemChapterBinding): RecyclerView.ViewHolder(itemBinding.root){

    }
}