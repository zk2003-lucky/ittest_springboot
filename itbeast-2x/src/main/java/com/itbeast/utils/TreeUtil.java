package com.itbeast.utils;



import com.itbeast.common.base.TreeNode;
import com.itbeast.entity.Dept;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/20
 */
public class TreeUtil {

    /**
     * list 转通用树
     * @param list
     * @return
     * @param <T>
     */
    public static <T extends TreeNode<T>> List<T> buildTree(List<T> list){
        List<T> result=new ArrayList<>();

        //通过入参list整合成以节点id做为key,节点作为value Map
        Map<Long,T> mapNode=list.stream().collect(Collectors.toMap(T::getId, T->T));
        for(T node : list){
            T parent=mapNode.get(node.getParentId());
            if(parent!=null){
                parent.getChildren().add(node);
                continue;
            }
            result.add(node);
        }
        return  result;
    }

    /**
     * 明思梨集团/深圳分公司/研发部门
     * 递推获取部门层级
     * @param list
     * @param id
     * @return
     */
    public static String getDeptHierarchicalNameById(List<Dept> list, Long id){
        Map<Long, Dept> nodeMap = list.stream().collect(Collectors.toMap(Dept::getId, Dept -> Dept));
        Dept targetNode=nodeMap.get(id);
        StringBuilder hierarchicalName = new StringBuilder();
        while (targetNode!=null){
            hierarchicalName.insert(0,targetNode.getName());
            Dept parent=nodeMap.get(targetNode.getParentId());
            if(parent!=null){
                hierarchicalName.insert(0,"/");
            }
            targetNode=parent;
        }

        return hierarchicalName.toString();
    }
}
