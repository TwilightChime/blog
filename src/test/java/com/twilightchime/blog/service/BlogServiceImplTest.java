package com.twilightchime.blog.service;

import com.twilightchime.blog.convert.request.BlogCreateConvert;
import com.twilightchime.blog.convert.request.BlogUpdateConvert;
import com.twilightchime.blog.convert.vo.BlogDetailConvert;
import com.twilightchime.blog.convert.vo.BlogVoConvert;
import com.twilightchime.blog.dao.BlogRepository;
import com.twilightchime.blog.entity.Blog;
import com.twilightchime.blog.entity.Tag;
import com.twilightchime.blog.entity.Type;
import com.twilightchime.blog.entity.User;
import com.twilightchime.blog.exception.BusinessException;
import com.twilightchime.blog.mapper.BlogQueryMapper;
import com.twilightchime.blog.model.dto.blog.request.BlogCreateRequest;
import com.twilightchime.blog.model.vo.BlogDetailVO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BlogServiceImplTest {

    @Mock
    private BlogRepository blogRepository;
    @Mock
    private BlogDetailConvert blogDetailConvert;
    @Mock
    private BlogQueryMapper blogQueryMapper;
    @Mock
    private TypeService typeService;
    @Mock
    private TagService tagService;
    @Mock
    private UserService userService;
    @Mock
    private BlogCreateConvert blogCreateConvert;
    @Mock
    private BlogUpdateConvert blogUpdateConvert;
    @Mock
    private BlogVoConvert blogVoConvert;

    @InjectMocks
    private BlogServiceImpl blogService;

    @Test
    void createBlogResolvesAssociationsAndReturnsSavedBlog() {
        BlogCreateRequest request = new BlogCreateRequest();
        Blog blog = new Blog();
        Type type = new Type();
        Tag tag = new Tag("java");
        User user = new User();
        BlogDetailVO expected = new BlogDetailVO();
        Set<String> tagNames = Set.of("java");

        when(blogCreateConvert.toEntity(request)).thenReturn(blog);
        when(typeService.findOrThrowById(2L)).thenReturn(type);
        when(tagService.findOrCreateByNames(tagNames)).thenReturn(Set.of(tag));
        when(userService.findOrThrowById(3L)).thenReturn(user);
        when(blogRepository.save(blog)).thenReturn(blog);
        when(blogDetailConvert.toDetailVO(blog)).thenReturn(expected);

        BlogDetailVO actual = blogService.createBlog(request, 2L, tagNames, 3L);

        assertSame(expected, actual);
        assertSame(type, blog.getType());
        assertSame(tag, blog.getTags().iterator().next());
        assertSame(user, blog.getUser());
        verify(blogRepository).save(blog);
    }

    @Test
    void getBlogDetailThrowsWhenBlogDoesNotExist() {
        when(blogRepository.findById(42L)).thenReturn(Optional.empty());

        assertThrows(BusinessException.class, () -> blogService.getBlogDetail(42L));
        verifyNoInteractions(blogDetailConvert);
    }
}
