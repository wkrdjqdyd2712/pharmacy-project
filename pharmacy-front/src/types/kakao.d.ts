type PostcodDate = {
  address: string
}

type PostcodeOptions = {
  oncomplete: (data: PostcodDate) => VoidFunction
}

declare const kakao: {
  Postcode: new (option: PostcodeOptions) =>
  {open:()=> void}
}