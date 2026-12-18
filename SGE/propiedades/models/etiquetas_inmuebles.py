from odoo import fields, models

class etiquetas_inmuebles(models.Model):
    _name = "etiquetas.inmuebles"
    _description = "Modelo (tabla) para las etiquetas que califican las propiedades inmobiliariras"

    name = fields.Char("Nombre", required=True)
