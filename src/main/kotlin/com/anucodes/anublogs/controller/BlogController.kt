package com.anucodes.anublogs.controller

import com.anucodes.anublogs.entities.BlogData
import com.anucodes.anublogs.models.BlogDto
import com.anucodes.anublogs.models.UpdateDataDto
import com.anucodes.anublogs.services.BlogService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/v1")
class BlogController(
    private val blogService: BlogService
) {

    @PostMapping("/blogs")
    fun createNewBlog(@RequestBody blogDto: BlogDto): ResponseEntity<BlogData>{
        try {

            val newBlog = blogService.createBlog(blogDto)
            return ResponseEntity(newBlog,HttpStatus.CREATED)

        }catch (e: Exception){
            throw RuntimeException("User not created!")
        }
    }

    @PatchMapping("/title_update")
    fun updateTitle(@RequestBody updateDataDto: UpdateDataDto): ResponseEntity<BlogData>{
        try {

            val newBlog = blogService.updateTitle(updateDataDto.id, updateDataDto.dataUpdate)
            return ResponseEntity(newBlog, HttpStatus.ACCEPTED)

        }catch (e: Exception){
            throw RuntimeException("Update failed!")
        }
    }

    @PatchMapping("/content_update")
    fun updateContent(@RequestBody updateDataDto: UpdateDataDto): ResponseEntity<BlogData>{
        try {

            val newBlog = blogService.updateContent(updateDataDto.id, updateDataDto.dataUpdate)
            return ResponseEntity(newBlog, HttpStatus.ACCEPTED)

        }catch (e: Exception){
            throw RuntimeException("Update failed!")
        }
    }

    @DeleteMapping("/blogs/delete")
    fun deleteBlog(@RequestParam id: Long): ResponseEntity<String>{
        try {
            blogService.deleteBlog(id)
            return ResponseEntity("Blog deleted successfully", HttpStatus.OK)
        }catch(e: Exception){
            throw RuntimeException("Unable to delete the blog!")
        }
    }

    @GetMapping("/blogs/{id}")
    fun getBlog(@PathVariable id: Long): ResponseEntity<BlogData>{
        try {

            val blog = blogService.getBlog(id)
            return ResponseEntity(blog ,HttpStatus.OK)

        }catch (e: Exception){
            throw RuntimeException("Blog can't be fetched at the moment!")
        }
    }

    @GetMapping("/blogs")
    fun getAllBlogs(): ResponseEntity<List<BlogData>>{
        try {

            val allBlogs = blogService.getAllBlogs()
            return ResponseEntity(allBlogs, HttpStatus.OK)

        }catch (e: Exception){
            throw RuntimeException("Blogs can't be fetched at the moment!")
        }
    }

    @GetMapping("/blogs/filter")
    fun getFilteredBlogs(@RequestParam filterCategory: String): ResponseEntity<List<BlogData>>{
        try {

            val filteredBlogs = blogService.filterByCategories(filterCategory)
            return ResponseEntity(filteredBlogs ,HttpStatus.ACCEPTED)

        }catch (e: Exception){
            throw RuntimeException("Unable to get the filtered blogs!")
        }
    }

}