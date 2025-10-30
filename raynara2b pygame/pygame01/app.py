import pygame
from pygame.locals  import *
from sys import exit

pygame.init()
largura = 600
altura = 400

janela = pygame.display.set_mode((largura,altura))
pygame.display.set_caption("Meu Jogo em Pygame")

while True:
    for event in pygame.event.get(): 
        if event.type == QUIT:
            pygame.quit()
            exit()
    pygame.draw.rect(janela,(255,0,0),(200,300,40,20)) 
    pygame.draw.rect(janela,(0,255,0),(100,200,40,20)) 
    pygame.display.update()        