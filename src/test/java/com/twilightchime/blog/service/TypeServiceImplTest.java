package com.twilightchime.blog.service;

import com.twilightchime.blog.convert.request.TypeCreateConvert;
import com.twilightchime.blog.convert.request.TypeUpdateConvert;
import com.twilightchime.blog.convert.vo.TypeVoConvert;
import com.twilightchime.blog.dao.TypeRepository;
import com.twilightchime.blog.entity.Type;
import com.twilightchime.blog.exception.BusinessException;
import com.twilightchime.blog.model.dto.type.request.TypeCreateRequest;
import com.twilightchime.blog.model.dto.type.request.TypeUpdateRequest;
import com.twilightchime.blog.model.vo.TypeVO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TypeServiceImplTest {

    @Mock
    private TypeRepository typeRepository;
    @Mock
    private TypeVoConvert typeVoConvert;
    @Mock
    private TypeCreateConvert typeCreateConvert;
    @Mock
    private TypeUpdateConvert typeUpdateConvert;

    @InjectMocks
    private TypeServiceImpl typeService;

    @Test
    void createTypeConvertsAndSavesNewType() {
        TypeCreateRequest request = new TypeCreateRequest();
        request.setName("Backend");
        Type type = new Type();
        TypeVO expected = new TypeVO();
        when(typeRepository.existsByName("Backend")).thenReturn(false);
        when(typeCreateConvert.toEntity(request)).thenReturn(type);
        when(typeRepository.save(type)).thenReturn(type);
        when(typeVoConvert.toVo(type)).thenReturn(expected);

        assertSame(expected, typeService.createType(request));
        verify(typeRepository).save(type);
    }

    @Test
    void createTypeRejectsDuplicateName() {
        TypeCreateRequest request = new TypeCreateRequest();
        request.setName("Backend");
        when(typeRepository.existsByName("Backend")).thenReturn(true);

        BusinessException exception = assertThrows(BusinessException.class, () -> typeService.createType(request));

        assertEquals("分类名称已存在", exception.getMessage());
        verifyNoInteractions(typeCreateConvert);
        verify(typeRepository, never()).save(any(Type.class));
    }

    @Test
    void updateTypeRejectsDuplicateNameBeforeLoadingEntity() {
        TypeUpdateRequest request = new TypeUpdateRequest();
        request.setId(1L);
        request.setName("Backend");
        when(typeRepository.existsByName("Backend")).thenReturn(true);

        assertThrows(BusinessException.class, () -> typeService.updateType(request));

        verify(typeRepository, never()).findById(any());
        verifyNoInteractions(typeUpdateConvert);
    }
}
