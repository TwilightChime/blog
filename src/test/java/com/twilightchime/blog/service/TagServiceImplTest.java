package com.twilightchime.blog.service;

import com.twilightchime.blog.convert.vo.TagVoConvert;
import com.twilightchime.blog.dao.TagRepository;
import com.twilightchime.blog.entity.Tag;
import com.twilightchime.blog.exception.BusinessException;
import com.twilightchime.blog.model.dto.tag.request.TagCreateRequest;
import com.twilightchime.blog.model.dto.tag.request.TagUpdateRequest;
import com.twilightchime.blog.model.vo.TagVO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TagServiceImplTest {

    @Mock
    private TagRepository tagRepository;
    @Mock
    private TagVoConvert tagVoConvert;

    @InjectMocks
    private TagServiceImpl tagService;

    @Test
    void createTagReusesExistingTag() {
        Tag existing = new Tag("java");
        TagVO expected = new TagVO();
        TagCreateRequest request = new TagCreateRequest();
        request.setName("java");
        when(tagRepository.findByName("java")).thenReturn(Optional.of(existing));
        when(tagVoConvert.toVo(existing)).thenReturn(expected);

        assertSame(expected, tagService.createTag(request));

        verify(tagRepository, never()).save(any(Tag.class));
    }

    @Test
    void createTagSavesWhenNameIsNew() {
        TagCreateRequest request = new TagCreateRequest();
        request.setName("java");
        TagVO expected = new TagVO();
        when(tagRepository.findByName("java")).thenReturn(Optional.empty());
        when(tagRepository.save(any(Tag.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(tagVoConvert.toVo(any(Tag.class))).thenReturn(expected);

        assertSame(expected, tagService.createTag(request));

        verify(tagRepository).save(argThat(tag -> "java".equals(tag.getName())));
    }

    @Test
    void updateTagRejectsDuplicateName() {
        TagUpdateRequest request = new TagUpdateRequest();
        request.setId(1L);
        request.setName("taken");
        when(tagRepository.existsByName("taken")).thenReturn(true);

        BusinessException exception = assertThrows(BusinessException.class, () -> tagService.updateTag(request));

        assertEquals("标签名已存在", exception.getMessage());
        verify(tagRepository, never()).findById(any());
    }
}
