## JPA常见问题与解决方案
### 1. N+1查询问题
- 问题描述：查询主实体时，关联实体产生额外查询
- 解决方案：
1. 使用JOIN FETCH
    ```java
   @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees WHERE d.id = :id")
    Department findDepartmentWithEmployees(@Param("id") Long id);
   ```
2. 使用@EntityGraph
    ```java
   @EntityGraph(attributePaths = {"employees"})
   Department findById(Long id);
   ```
### 2. 乐观锁冲突
### 3. 大对象处理
处理CLOB/BLOB：
```java
@Entity
public class Document {
    @Id
    private Long id;

   /**
    * 使用 byte[] 作为存储类型，适合二进制大对象（BLOB）
    * 对于文本大对象（CLOB），可使用 String 类型
    */
    @Lob
    @Basic(fetch = FetchType.LAZY)
    private byte[] content;
}
```