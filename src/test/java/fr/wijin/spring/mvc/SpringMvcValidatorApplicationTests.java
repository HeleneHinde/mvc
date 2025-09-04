package fr.wijin.spring.mvc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import org.springframework.test.web.servlet.setup.DefaultMockMvcBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class SpringMvcValidatorApplicationTests {

	public static final String GET_CUSTOMERS_URI = "/listCustomers";
	public static final String CREATE_CUSTOMER_URI = "/createCustomer";
	public static final String FIRST_NAME = "John";
	public static final String LAST_NAME = "Doe";
	public static final String COMPANY = "Entreprise";
	public static final String MAIL = "mail@mail.com";
	public static final String PHONE = "0202020202";
	public static final String MOBILE = "0606060606";
	public static final String NOTES = "Les notes";
	public static final String ACTIVE = "true";

	@Autowired
	private WebApplicationContext wac;

	private MockMvc mockMvc;

	@BeforeEach
	public void setup() {
		DefaultMockMvcBuilder builder = MockMvcBuilders.webAppContextSetup(this.wac)
				.apply(springSecurity());

		this.mockMvc = builder.build();

	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void checkListCustomersThenSuccess() throws Exception {
		MockHttpServletRequestBuilder listCustomers = get(GET_CUSTOMERS_URI);

		mockMvc.perform(listCustomers).andExpect(model().hasNoErrors());
	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void checkCustomerInfoWhenFirstnameMissingNameThenFailure() throws Exception {
		MockHttpServletRequestBuilder createCustomer = post(CREATE_CUSTOMER_URI).param("lastname", LAST_NAME)
				.param("company", COMPANY).param("mail", MAIL).param("phone", PHONE).param("mobile", MOBILE)
				.param("notes", NOTES).param("active", ACTIVE);

		mockMvc.perform(createCustomer).andExpect(model().hasErrors());
	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void checkCustomerInfoWhenLastnameMissingNameThenFailure() throws Exception {
		MockHttpServletRequestBuilder createCustomer = post(CREATE_CUSTOMER_URI).param("firstname", FIRST_NAME)
				.param("company", COMPANY).param("mail", MAIL).param("phone", PHONE).param("mobile", MOBILE)
				.param("notes", NOTES).param("active", ACTIVE);

		mockMvc.perform(createCustomer).andExpect(model().hasErrors());
	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void checkCustomerInfoWhenFirstnameTooShortThenFailure() throws Exception {
		MockHttpServletRequestBuilder createCustomer = post(CREATE_CUSTOMER_URI).param("firstname", "A")
				.param("lastname", LAST_NAME).param("company", COMPANY).param("mail", MAIL).param("phone", PHONE)
				.param("mobile", MOBILE).param("notes", NOTES).param("active", ACTIVE);

		mockMvc.perform(createCustomer).andExpect(model().hasErrors());
	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void checkCustomerInfoWhenLastnameTooShortThenFailure() throws Exception {
		MockHttpServletRequestBuilder createCustomer = post(CREATE_CUSTOMER_URI).param("firstname", FIRST_NAME)
				.param("lastname", "A").param("company", COMPANY).param("mail", MAIL).param("phone", PHONE)
				.param("mobile", MOBILE).param("notes", NOTES).param("active", ACTIVE);

		mockMvc.perform(createCustomer).andExpect(model().hasErrors());
	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void checkCustomerInfoWhenCompanyMissingThenFailure() throws Exception {
		MockHttpServletRequestBuilder createCustomer = post(CREATE_CUSTOMER_URI).param("firstname", FIRST_NAME)
				.param("lastname", LAST_NAME).param("mail", MAIL).param("phone", PHONE).param("mobile", MOBILE)
				.param("notes", NOTES).param("active", ACTIVE);

		mockMvc.perform(createCustomer).andExpect(model().hasErrors());
	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void checkCustomerInfoWhenPhoneTooShortThenFailure() throws Exception {
		MockHttpServletRequestBuilder createCustomer = post(CREATE_CUSTOMER_URI).param("firstname", FIRST_NAME)
				.param("lastname", LAST_NAME).param("company", COMPANY).param("mail", MAIL).param("phone", "030303")
				.param("mobile", MOBILE).param("notes", NOTES).param("active", ACTIVE);

		mockMvc.perform(createCustomer).andExpect(model().hasErrors());
	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void checkCustomerInfoWhenValidRequestThenSuccess() throws Exception {
		MockHttpServletRequestBuilder createCustomer = post(CREATE_CUSTOMER_URI).param("firstname", FIRST_NAME)
				.param("lastname", LAST_NAME).param("company", COMPANY).param("mail", MAIL).param("phone", PHONE)
				.param("mobile", MOBILE).param("notes", NOTES).param("active", ACTIVE);

		mockMvc.perform(createCustomer).andExpect(model().hasNoErrors());
	}

}
