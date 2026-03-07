import 'vant/lib/index.css'
import { Button, Form, Field, CellGroup, Popup, DatePicker, Picker, Toast } from 'vant'
import type { App } from 'vue'

export function setupVant(app: App) {
  app
    .use(Button)
    .use(Form)
    .use(Field)
    .use(CellGroup)
    .use(Popup)
    .use(DatePicker)
    .use(Picker)
    .use(Toast)
}
