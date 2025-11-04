package student.projects.fkj_consultants_app.models

sealed class MaterialListItem {
    data class CategoryHeader(val categoryName: String) : MaterialListItem()
    data class MaterialEntry(val product: Product) : MaterialListItem()
}
