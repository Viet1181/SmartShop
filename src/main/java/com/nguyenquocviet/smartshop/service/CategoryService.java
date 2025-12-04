package com.nguyenquocviet.smartshop.service;

import com.nguyenquocviet.smartshop.entity.Category;
import com.nguyenquocviet.smartshop.payloads.CategoryDTO;
import com.nguyenquocviet.smartshop.payloads.CategoryResponse;

public interface CategoryService {

    CategoryDTO createCategory(Category category);

    CategoryResponse getCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    CategoryDTO updateCategory(Category category, Long categoryId);

    String deleteCategory(Long categoryId);

    CategoryDTO getCategoryById(Long categoryId);
}
