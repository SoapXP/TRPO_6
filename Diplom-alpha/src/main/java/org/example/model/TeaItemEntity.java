package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tea_inems")
public class TeaItemEntity {
    private int idTeaitems;
    private String teaitemName;
    private int categoryId;
    private boolean deleted;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_item")
    public int getIdTeaitems() {
        return idTeaitems;
    }

    public void setIdTeaitems(int idTeaitems) {
        this.idTeaitems = idTeaitems;
    }

    @Basic
    @Column(name = "item_name")
    public String getTeaitenName() {
        return teaitemName;
    }

    public void setTeaitenName(String teaitemName) {
        this.teaitemName = teaitemName;
    }

    @Basic
    @Column(name = "category_id")
    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    @Basic
    @Column(name = "deleted")
    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        TeaItemEntity that = (TeaItemEntity) o;

        if (idTeaitems != that.idTeaitems) return false;
        if (categoryId != that.categoryId) return false;
        return teaitemName != null ? teaitemName.equals(that.teaitemName) : that.teaitemName == null;
    }

    @Override
    public int hashCode() {
        int result = idTeaitems;
        result = 31 * result + (teaitemName != null ? teaitemName.hashCode() : 0);
        result = 31 * result + categoryId;
        return result;
    }

}