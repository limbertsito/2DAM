from odoo import fields, models
from datetime import timedelta


class inmuebles(models.Model):
    _name = "propiedades.inmuebles"  # tabla llamada propiedades_inmuebles
    _description = "Propiedades inmuebles"

    name = fields.Char(string="Nombre", required=True)
    descripcion = fields.Text(string="Descripcion")
    cliente_id = fields.Many2one("res.partner", string="Comprador", copy=False)
    agente_id = fields.Many2one("res.users", string="vendedor", default=lambda self: self.env.user)
    tipos_id = fields.Many2one("tipos.inmuebles", string="Tipo")
    etiquetas_ids = fields.Many2many ("etiquetas.inmuebles", string="Etiquetas")
    ofertas_ids = fields.One2many("ofertas.inmuebles", "inmueble_id", string="Ofertas")
    codigo_postal = fields.Char(string="Codigo Postal")
    fecha_disponibilidad = fields.Date(string="Fecha de disponibilidad",
                                       copy=False,
                                       default=lambda self: fields.Date.today() + timedelta(days=90))
    precio_esperado = fields.Float(string="Precio Esperado", required=True)
    precio_venta = fields.Float(string="Precio venta", readonly=True, copy=False)
    dormitorios = fields.Integer(string="Nº Dormitorios", default=2)
    salon = fields.Integer(string="Tamano del salon")
    fachadas = fields.Integer(string="Nº fachadas")
    garage = fields.Boolean(string="Garage")
    jardin = fields.Boolean(string="Jardin")
    area_jardin = fields.Integer(string="Tamanio del Jardin m2")
    orientacion_jardin = fields.Selection([
        ('norte', 'Norte'),
        ('sur', 'Sur'),
        ('este', 'Este'),
        ('oeste', 'Oeste')
    ], string="Orientacion del jardin")
    active = fields.Boolean(string="Activo", default=True)
    state = fields.Selection([
        ("nuevo", "Nuevo"),
        ("oferta_recibida", "Oferta Recibida"),
        ("oferta_aceptada", "Oferta Aceptada"),
        ("vendido", "Vendido"),
        ("cancelado", "Cancelado")
    ],
        string="Estado",
        required=True,
        copy=False,
        default="nuevo")
