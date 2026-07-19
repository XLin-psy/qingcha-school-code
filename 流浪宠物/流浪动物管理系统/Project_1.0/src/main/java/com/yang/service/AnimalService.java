package com.yang.service;

import com.yang.bean.AdoptRelationship;
import com.yang.bean.Animal;
import com.yang.mapper.AnimalMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2021/1/4-21:01
 */
@Service
public class AnimalService {
    @Autowired
    private AnimalMapper animalMapper;

    public Map<Integer,Animal> getAllAnimal()
    {
        Map<Integer, Animal> allAnimal = animalMapper.getAllAnimal();

        return allAnimal;
    }

    /**
     *
     * @return 动物数量，用来做分页处理
     */
    public Integer getNumberOfAnimals(){
        return animalMapper.getNumberOfAnimals();
    }

    public Integer getNumberOfAnimalsAtUntreated()
    {
        return animalMapper.getNumberOfAnimalsAtUntreated();
    }

    public List<Animal> getAnimalsBySeparate(Integer currentPage,
                                             Integer pageSize)
    {

        return animalMapper.getAnimalsBySeparate(currentPage * pageSize, pageSize);
    }


    public Animal getAnimalById(Integer id)
    {
        Animal animalById = animalMapper.getAnimalById(id);
        return animalById;
    }

    public int updateAnimalPhotos(Integer animalId, FileInputStream photoFis)
    {
        int i = animalMapper.updateAnimalPhotos(animalId, photoFis);
        if (i!=0)
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }
    public int updateAnimalInfo(Animal animal,Integer varietiesId)
    {
        int i = animalMapper.updateAnimalInfo(animal.getAnimalName(),varietiesId,animal.getActivity()
        ,animal.getconditions(),animal.getDescribe(),animal.getSex(),animal.getState(),animal.getAnimalID());

        if (i!=0)
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }

    public int updateAnimalStateByAgreeToAdopt(Integer animalId)
    {
        int i = animalMapper.updateAnimalStateByAgreeToAdopt(animalId);
        if(i!=0)
        {
            return 1;
        }
        else {
            return 0;
        }
    }

    public int findMaxAnimalId()
    {
        return animalMapper.findMaxAnimalId();
    }

    public int insertNewAnimal(Animal animal)
    {
        return animalMapper.insertNewAnimal(animal.getAnimalName(),animal.getUserID(),
                animal.getFindDate(),animal.getVarietiesID(),animal.getActivity(),
                animal.getDescribe(),animal.getSex(),animal.getState(),animal.getAnimalID());
    }

}
