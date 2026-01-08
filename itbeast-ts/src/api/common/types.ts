export interface CaptchaDTO {
    width: number,
    height: number
}


export interface CaptchaVO {
    captchaToken: string,
    captchaImageBase64: string
}