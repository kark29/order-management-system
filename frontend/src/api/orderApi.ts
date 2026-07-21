import axios from "axios";
import type { OrderSearchRequest } from "../types/OrderSearchRequest";

const BASE_URL = "http://localhost:8080/api/orders";

export const getAllOrders = () => {
    return axios.get(BASE_URL);
};

export const createOrder = (order: any) => {
    return axios.post(BASE_URL, order);
};

export const deleteOrder = (id: number) => {
    return axios.delete(`${BASE_URL}/${id}`);
};

export const updateOrder = (id: number, order: any) => {
    return axios.put(`${BASE_URL}/${id}`, order);
};

export const searchOrders = (search: OrderSearchRequest) => {
    return axios.get(`${BASE_URL}/search`, {
        params: search
    });
};