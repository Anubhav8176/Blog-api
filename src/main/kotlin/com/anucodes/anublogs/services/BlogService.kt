package com.anucodes.anublogs.services

import com.anucodes.anublogs.entities.BlogData
import com.anucodes.anublogs.models.BlogDto
import com.anucodes.anublogs.repositories.BlogRepository
import org.springframework.stereotype.Service


@Service
class BlogService(
    private val blogRepository: BlogRepository
) {

    //Create a new Blog post
    fun createBlog(blogDto: BlogDto): BlogData{
        try {

            val newBlog = BlogData(
                title = blogDto.title,
                content = blogDto.content,
                category = blogDto.category,
                tags = blogDto.tags
            )

            val createdBlog = blogRepository.save(newBlog)

            return createdBlog

        }catch (e: Exception){
            throw RuntimeException("Failed to create blog")
        }
    }


    //Update an existing Blog post
    fun updateTitle(id: Long, title: String): BlogData{
        try {

            val blogData = blogRepository.findById(id).orElseThrow{
                RuntimeException("User not found!")
            }
            blogData.title = title

            val newData  = blogRepository.save(blogData)
            return newData

        }catch (e: Exception){
            throw RuntimeException("Unable to update the title.")
        }
    }

    fun updateContent(id: Long, content: String): BlogData{
        try {

            val blogData = blogRepository.findById(id).orElseThrow {
                RuntimeException("User not found")
            }
            blogData.content = content

            val newData = blogRepository.save(blogData)
            return newData

        }catch (e: Exception){
            throw RuntimeException("Unable to update the content.")
        }
    }


    //Delete an existing Blog post
    fun deleteBlog(id: Long){
        try {
            blogRepository.deleteById(id)
        }catch (e: Exception){
            throw RuntimeException("Can't delete the blog. Try again later")
        }
    }


    //Get a single blog post
    fun getBlog(id: Long): BlogData{
        try{

            val blogData = blogRepository.findById(id).orElseThrow{
                RuntimeException("Blog not found")
            }
            return blogData

        }catch (e: Exception){
            throw RuntimeException("Couldn't find the blog")
        }
    }


    //Get all blog posts
    fun getAllBlogs(): List<BlogData>{
        try {

            val blogResponse = blogRepository.findAll()

            return blogResponse

        }catch (e: Exception){
            throw RuntimeException("Couldn't fetch the blogs")
        }
    }


    //Filter blog posts by a search term
    fun filterByCategories(category: String): List<BlogData>{
        try {

            val filteredBlogs = blogRepository.getBlogDataByCategory(category)
            return filteredBlogs

        }catch (e: Exception){
            throw RuntimeException("Unable to fetch the filtered blogs")
        }
    }

}