package com.math.payment.application.contact.service;

import com.math.payment.application.contact.dto.response.ContactResponse;
import com.math.payment.application.contact.specification.ContactSpecification;
import com.math.payment.application.contact.specification.filter.ContactFilter;
import com.math.payment.domain.contact.entity.Contact;
import com.math.payment.domain.contact.repository.ContactRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ContactServiceImplTest {

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ContactServiceImpl contactService;

    @Nested
    class FindAll{

        @Test
        void shouldFindAllSuccessfully(){
            ContactFilter contactFilter =
                    new ContactFilter(null, null, null);
            int pageNumber = 0;
            int pageSize = 20;

            Pageable pageable = PageRequest.of(pageNumber, pageSize,
                    Sort.by(
                            Sort.Order.desc("createdAt"),
                            Sort.Order.asc("name")
                    ));

            Page<Contact> page = new PageImpl<>(List.of(
                    new Contact("NAME", "EMAIL@EMAIL.COM", null)
            ));

            when(contactRepository.findAll(any(Specification.class), eq(pageable)))
                    .thenReturn(page);

            Page<ContactResponse> contactResponse =
                    contactService.findAll(pageNumber, pageSize, contactFilter);

            verify(contactRepository).findAll(any(Specification.class), eq(pageable));

            Assertions.assertEquals(1, contactResponse.getSize());
        }

    }
}