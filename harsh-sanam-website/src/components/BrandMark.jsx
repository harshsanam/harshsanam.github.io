export function BrandMark({ size = 34 }) {
  return (
    <svg
      width={size}
      height={size}
      viewBox="0 0 64 64"
      fill="none"
      aria-hidden="true"
    >
      <path
        d="M22 6H42L58 22V42L42 58H22L6 42V22L22 6Z"
        fill="#6546F5"
        fillOpacity="0.16"
        stroke="#927BFF"
        strokeWidth="3"
      />
      <path
        d="M19 20V44M29 20V44M19 32H29"
        stroke="#FFFFFF"
        strokeWidth="3.5"
        strokeLinecap="square"
      />
      <path
        d="M45 20H35V32H45V44H35"
        stroke="#927BFF"
        strokeWidth="3.5"
        strokeLinecap="square"
        strokeLinejoin="miter"
      />
    </svg>
  );
}
