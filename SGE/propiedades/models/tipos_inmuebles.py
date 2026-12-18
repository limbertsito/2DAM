from odoo import fields, models


class tipos_inmuebles(models.Model):
    _name = "tipos.inmuebles"
    _descripcion = "Modelo (tabla) para los tipos de propiedades inmobiliarias"

    name = fields.Char("Nombre", required=True)