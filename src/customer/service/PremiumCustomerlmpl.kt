package com.example.crm.app.customer.service

import com.example.crm.customer.model.Customer
import com.example.crm.customer.repository.ICustomerRepository
import com.example.crm.customer.service.CustomerService
import com.example.crm.customer.service.CustomerServiceImpl

open class PremiumCustomerlmpl(private val customerRepository: ICustomerRepository) : CustomerServiceImpl(customerRepository) {
    override fun createCustomer(customer: Customer): Customer {
        return super.createCustomer(customer)
    }

    override fun updateCustomer(customer: Customer): Customer {
        if (!customer.isPremium) {
            throw IllegalArgumentException("Only premium customer is allowed")
        }
        return super.updateCustomer(customer)
    }

    override fun findCustomerById(id: String): Customer? {
        val customer = customerRepository.findById(id)

        if (customer == null) {
            throw IllegalArgumentException("No customer with this id")
        }

        if (!customer.isPremium) {
            throw IllegalArgumentException("Only premium customer is allowed")
        }
        return super.findCustomerById(id)
    }

    override fun listCustomers(): List<Customer> {
        return super.listCustomers()
    }

    override fun listActiveCustomers(): List<Customer> {
        return super.listActiveCustomers()
    }

    private fun validateCustomer(customer: Customer) {
//        if (customer.status == CustomerStatus.INACTIVE) {
//            throw IllegalArgumentException("Inactive customer is not allowed")
//        }
        if (customerRepository.findById(customer.id) != null) {
            throw IllegalArgumentException("Customer with this ID already exist")
        }
        require(customer.id.isNotBlank()) { "Customer ID cannot be blank" }
        require(customer.firstName.isNotBlank()) { "Customer first name cannot be blank" }
        require(customer.lastName.isNotBlank()) { "Customer last name cannot be blank" }
        require(customer.phone.isNotBlank()) { "Customer phone cannot be blank" }
        require(customer.email.isNotBlank()) { "Customer email cannot be blank" }
        require(customer.status != null) { "Customer status cannot be null" }
        require(customer.createdAt != null) { "Customer creation date cannot be null" }
    }
}