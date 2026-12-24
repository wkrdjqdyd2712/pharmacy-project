type PostcodDate = {
  address: string
}

type PostcodeOptions = {
  oncomplete: (data: PostcodDate) => void
}

declare const kakao: {
  Postcode: new (option: PostcodeOptions) => { open: () => void }
}
