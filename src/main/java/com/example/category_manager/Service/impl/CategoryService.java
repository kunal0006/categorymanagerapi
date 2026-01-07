package com.example.category_manager.Service.impl;

import com.example.category_manager.DTO.DTO;
import com.example.category_manager.Service.Service;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@org.springframework.stereotype.Service
@Getter
@Setter


public class CategoryService implements Service {

    private static Map<Long, DTO> Categories= new HashMap<Long,DTO>();
    private static long nextId = 1;
    public DTO addCategory(DTO dto) {   // <-- this must exist
        dto.setId(nextId++);
        Categories.put(dto.getId(), dto);
        return dto;
    }

    DTO getById(long id){
        return Categories.get(id);
    }

    DTO updateCategory(Long  Id,DTO dto){

        return Categories.put(Id,dto);

    }

    DTO DeleteCategory(Long  Id){
        return Categories.remove(Id);
    }


}
