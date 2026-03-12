import request from '../utils/request'

export function getModels(params) {
  return request({
    url: '/models',
    method: 'get',
    params,
  })
}

export function getOllamaModels() {
  return request({
    url: '/models/ollama',
    method: 'get',
  })
}

export function syncModels() {
  return request({
    url: '/models/sync',
    method: 'post',
  })
}

export function deleteModel(name) {
  return request({
    url: `/models/${name}`,
    method: 'delete',
  })
}
