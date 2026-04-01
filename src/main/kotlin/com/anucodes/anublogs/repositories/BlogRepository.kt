package com.anucodes.anublogs.repositories

import com.anucodes.anublogs.entities.BlogData
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional


@Repository
interface BlogRepository: JpaRepository<BlogData, Long> {

    fun getBlogDataByCategory(category: String): List<BlogData>

}