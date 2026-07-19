package com.yang.bean;


import java.io.Serializable;
import java.util.Date;

/**
 * 对应数据库的 领养关系表
 *
 */
public class AdoptRelationship implements Serializable
{
    private Integer id;
    private Integer userId;
    private Integer animalId;
    private Date adoptDate;
    private Integer adminId;
    private Integer state;
    private Integer dealWith;
    private Animal animal;
    private Admin admin;
    private User user;
    private Varieties varieties;


    public AdoptRelationship()
    {
    }

    public AdoptRelationship(Integer id, Integer userId, Integer animalId,
                             Date adoptDate, Integer adminId, Integer state,
                             Integer dealWith, Animal animal, Admin admin,
                             User user, Varieties varieties)
    {
        this.id = id;
        this.userId = userId;
        this.animalId = animalId;
        this.adoptDate = adoptDate;
        this.adminId = adminId;
        this.state = state;
        this.dealWith = dealWith;
        this.animal = animal;
        this.admin = admin;
        this.user = user;
        this.varieties = varieties;
    }

    public Integer getUserId()
    {
        return userId;
    }


    public User getUser()
    {
        return user;
    }

    public void setUser(User user)
    {
        this.user = user;
    }

    public Varieties getVarieties()
    {
        return varieties;
    }

    public void setVarieties(Varieties varieties)
    {
        this.varieties = varieties;
    }

    public void setUserId(Integer userId)
    {
        this.userId = userId;
    }

    public Integer getAnimalId()
    {
        return animalId;
    }

    public void setAnimalId(Integer animalId)
    {
        this.animalId = animalId;
    }

    public Date getAdoptDate()
    {
        return adoptDate;
    }

    public void setAdoptDate(Date adoptDate)
    {
        this.adoptDate = adoptDate;
    }

    public Integer getAdminId()
    {
        return adminId;
    }

    public void setAdminId(Integer adminId)
    {
        this.adminId = adminId;
    }

    public Integer getState()
    {
        return state;
    }

    public void setState(Integer state)
    {
        this.state = state;
    }

    public Integer getDealWith()
    {
        return dealWith;
    }

    public void setDealWith(Integer dealWith)
    {
        this.dealWith = dealWith;
    }

    public Animal getAnimal()
    {
        return animal;
    }

    public void setAnimal(Animal animal)
    {
        this.animal = animal;
    }

    public Admin getAdmin()
    {
        return admin;
    }

    public void setAdmin(Admin admin)
    {
        this.admin = admin;
    }

    public Integer getId()
    {
        return id;
    }

    public void setId(Integer id)
    {
        this.id = id;
    }

    @Override
    public String toString()
    {
        return "AdoptRelationship{" +
                "id=" + id +
                ", userId=" + userId +
                ", animalId=" + animalId +
                ", adoptDate=" + adoptDate +
                ", adminId=" + adminId +
                ", state=" + state +
                ", dealWith=" + dealWith +
                ", animal=" + animal +
                ", admin=" + admin +
                ", user=" + user +
                ", varieties=" + varieties +
                '}';
    }
}
