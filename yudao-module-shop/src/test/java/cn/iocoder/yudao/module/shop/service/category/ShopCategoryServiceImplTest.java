package cn.iocoder.yudao.module.shop.service.category;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.module.shop.controller.admin.category.vo.ShopCategorySaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.category.ShopCategoryDO;
import cn.iocoder.yudao.module.shop.dal.mysql.category.ShopCategoryMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.product.ShopProductMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_CATEGORY_NAME_DUPLICATE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopCategoryServiceImplTest {

    private ShopCategoryMapper categoryMapper;
    private ShopProductMapper productMapper;
    private ShopCategoryServiceImpl categoryService;

    @BeforeEach
    void setUp() {
        categoryMapper = mock(ShopCategoryMapper.class);
        productMapper = mock(ShopProductMapper.class);
        categoryService = new ShopCategoryServiceImpl();
        ReflectionTestUtils.setField(categoryService, "categoryMapper", categoryMapper);
        ReflectionTestUtils.setField(categoryService, "productMapper", productMapper);
    }

    @Test
    void createCategory_rejectsDuplicateName() {
        when(categoryMapper.selectCountByNameExcludeId("饮料", null)).thenReturn(2L);

        ShopCategorySaveReqVO reqVO = new ShopCategorySaveReqVO();
        reqVO.setName("饮料");
        reqVO.setParentId(0L);
        reqVO.setSort(0);
        reqVO.setStatus(0);

        ServiceException exception = assertThrows(ServiceException.class,
                () -> categoryService.createCategory(reqVO));
        assertEquals(SHOP_CATEGORY_NAME_DUPLICATE.getCode(), exception.getCode());
    }

    @Test
    void updateCategory_allowsSameNameOnCurrentCategory() {
        ShopCategoryDO exists = new ShopCategoryDO();
        exists.setId(1L);
        exists.setName("饮料");
        when(categoryMapper.selectById(1L)).thenReturn(exists);
        when(categoryMapper.selectCountByNameExcludeId("饮料", 1L)).thenReturn(0L);

        ShopCategorySaveReqVO reqVO = new ShopCategorySaveReqVO();
        reqVO.setId(1L);
        reqVO.setName("饮料");
        reqVO.setParentId(0L);
        reqVO.setSort(0);
        reqVO.setStatus(0);

        categoryService.updateCategory(reqVO);

        verify(categoryMapper).updateById(org.mockito.ArgumentMatchers.any(ShopCategoryDO.class));
    }

}
