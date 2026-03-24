package com.example.crm.customer.service

import com.example.crm.app.Constant.CRMConstants
import com.example.crm.customer.model.Customer
import com.example.crm.customer.model.CustomerStatus
import com.example.crm.customer.repository.ICustomerRepository

open class CustomerServiceImpl(private val customerRepository: ICustomerRepository) : CustomerService {
    override fun createCustomer(customer: Customer): Customer {
        validateCustomer(customer)
        if (customerRepository.findById(customer.id) != null) {
            throw IllegalArgumentException(CRMConstants.ERROR_CUSTOMER_ALREADY_EXISTS)
        }
        return customerRepository.create(customer)
    }

    override fun updateCustomer(customer: Customer): Customer {
        validateCustomer(customer)
        val existingCustomer = customerRepository.findById(customer.id)
        if (existingCustomer == null) {
            throw IllegalArgumentException(CRMConstants.ERROR_CUSTOMER_NOT_FOUND)
        }
        return customerRepository.update(customer)
    }

    override fun findCustomerById(id: String): Customer? {
        val customer = customerRepository.findById(id)

        if (customer == null) {
            throw IllegalArgumentException(CRMConstants.ERROR_CUSTOMER_NOT_FOUND)
        }
        return customer
    }

    override fun listCustomers(): List<Customer> {
        return customerRepository.findAll()
    }

    override fun listActiveCustomers(): List<Customer> {
        return customerRepository.listActiveCustomers()
    }

    private fun validateCustomer(customer: Customer) {
        if (customer.status == CustomerStatus.INACTIVE) {
            throw IllegalArgumentException(CRMConstants.ERROR_CUSTOMER_IS_INACTIVE)
        }

        require(customer.id.isNotBlank()) { CRMConstants.ERROR_CUSTOMER_ID_REQUIRED }
        require(customer.firstName.isNotBlank()) { CRMConstants.ERROR_FIRST_NAME_REQUIRED }
        require(customer.lastName.isNotBlank()) { CRMConstants.ERROR_LAST_NAME_REQUIRED }
        require(customer.phone.isNotBlank()) { CRMConstants.ERROR_PHONE_REQUIRED }
        require(customer.email.isNotBlank()) { CRMConstants.ERROR_EMAIL_REQUIRED }
        require(customer.status != null) { CRMConstants.ERROR_STATUS_REQUIRED }
        require(customer.createdAt != null) { CRMConstants.ERROR_CREATED_AT_REQUIRED }

    }
}
