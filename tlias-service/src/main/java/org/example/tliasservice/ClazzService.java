package org.example.tliasservice;

import org.example.tliaspojo.*;

public interface ClazzService {
    PageResult<ClazzResult> pageFind(PageRequest pageRequest);

    void deleteById(Integer id);

    void add(Clazz clazz);

    Object getById(Integer id);

    void update(ClazzQuray clazz);

    Object list();
}
