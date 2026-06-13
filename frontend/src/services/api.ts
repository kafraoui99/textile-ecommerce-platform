import axios from 'axios';

const API_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const productService = {
  getAll: () => api.get('/products'),
  getById: (id: number) => api.get(`/products/${id}`),
  search: (query: string) => api.get(`/products/search?q=${query}`),
  getByCategory: (category: string) => api.get(`/products/category/${category}`),
  create: (product: any) => api.post('/products', product),
  update: (id: number, product: any) => api.put(`/products/${id}`, product),
  delete: (id: number) => api.delete(`/products/${id}`),
};

export const orderService = {
  create: (order: any) => api.post('/orders', order),
  getById: (id: number) => api.get(`/orders/${id}`),
  getByNumber: (orderNumber: string) => api.get(`/orders/number/${orderNumber}`),
  getByCustomer: (email: string) => api.get(`/orders/customer/${email}`),
  confirm: (id: number) => api.put(`/orders/${id}/confirm`),
  ship: (id: number) => api.put(`/orders/${id}/ship`),
  deliver: (id: number) => api.put(`/orders/${id}/deliver`),
};

export default api;