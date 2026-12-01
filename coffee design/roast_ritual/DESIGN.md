---
name: Roast & Ritual
colors:
  surface: '#fff8f3'
  surface-dim: '#e2d9ce'
  surface-bright: '#fff8f3'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#fcf2e7'
  surface-container: '#f6ece1'
  surface-container-high: '#f1e7dc'
  surface-container-highest: '#ebe1d6'
  on-surface: '#1f1b14'
  on-surface-variant: '#504440'
  inverse-surface: '#353028'
  inverse-on-surface: '#f9efe4'
  outline: '#827470'
  outline-variant: '#d3c3be'
  surface-tint: '#74584e'
  primary: '#090100'
  on-primary: '#ffffff'
  primary-container: '#2c1810'
  on-primary-container: '#9e7e73'
  inverse-primary: '#e3bfb2'
  secondary: '#845326'
  on-secondary: '#ffffff'
  secondary-container: '#febc85'
  on-secondary-container: '#78491d'
  tertiary: '#0d0101'
  on-tertiary: '#ffffff'
  tertiary-container: '#301615'
  on-tertiary-container: '#a47c78'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#ffdbce'
  primary-fixed-dim: '#e3bfb2'
  on-primary-fixed: '#2a170f'
  on-primary-fixed-variant: '#5a4137'
  secondary-fixed: '#ffdcc2'
  secondary-fixed-dim: '#fab983'
  on-secondary-fixed: '#2e1500'
  on-secondary-fixed-variant: '#683c11'
  tertiary-fixed: '#ffdad7'
  tertiary-fixed-dim: '#eabcb8'
  on-tertiary-fixed: '#2e1413'
  on-tertiary-fixed-variant: '#5f3e3c'
  background: '#fff8f3'
  on-background: '#1f1b14'
  surface-variant: '#ebe1d6'
typography:
  headline-lg:
    fontFamily: Plus Jakarta Sans
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
    letterSpacing: -0.02em
  headline-lg-mobile:
    fontFamily: Plus Jakarta Sans
    fontSize: 28px
    fontWeight: '700'
    lineHeight: 36px
    letterSpacing: -0.02em
  headline-md:
    fontFamily: Plus Jakarta Sans
    fontSize: 24px
    fontWeight: '700'
    lineHeight: 32px
    letterSpacing: -0.015em
  headline-sm:
    fontFamily: Plus Jakarta Sans
    fontSize: 20px
    fontWeight: '600'
    lineHeight: 28px
    letterSpacing: -0.01em
  title-lg:
    fontFamily: Plus Jakarta Sans
    fontSize: 18px
    fontWeight: '600'
    lineHeight: 24px
    letterSpacing: 0em
  title-md:
    fontFamily: Manrope
    fontSize: 16px
    fontWeight: '600'
    lineHeight: 22px
    letterSpacing: 0em
  body-lg:
    fontFamily: Manrope
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
    letterSpacing: 0em
  body-md:
    fontFamily: Manrope
    fontSize: 14px
    fontWeight: '400'
    lineHeight: 20px
    letterSpacing: 0.01em
  body-sm:
    fontFamily: Manrope
    fontSize: 12px
    fontWeight: '400'
    lineHeight: 18px
    letterSpacing: 0.01em
  label-lg:
    fontFamily: Manrope
    fontSize: 14px
    fontWeight: '600'
    lineHeight: 20px
    letterSpacing: 0.02em
  label-md:
    fontFamily: Manrope
    fontSize: 12px
    fontWeight: '600'
    lineHeight: 16px
    letterSpacing: 0.03em
  label-sm:
    fontFamily: Manrope
    fontSize: 11px
    fontWeight: '700'
    lineHeight: 14px
    letterSpacing: 0.04em
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  gutter: 1rem
  margin: 1.25rem
  space-xs: 0.25rem
  space-sm: 0.5rem
  space-md: 1rem
  space-lg: 1.5rem
  space-xl: 2rem
---

## Brand & Style

This design system embodies the tactile warmth, sensory richness, and unhurried comfort of an artisanal neighborhood coffee house. Designed for a mobile coffee ordering and loyalty application, it targets daily commuters, remote workers, and specialty coffee enthusiasts who value both craft and convenience. The interface should evoke the feeling of holding a warm ceramic mug—inviting, grounded, and effortlessly approachable.

The visual language blends **Minimalism** with **Tactile** warmth:
- **Generous breathing room:** Clean, uncluttered layouts let high-resolution beverage photography and crisp pricing take center stage.
- **Organic warmth:** Softly rounded containers, creamy off-white surfaces, and diffused espresso-tinted shadows replace sterile pure whites and harsh black drops.
- **High-contrast clarity:** Deep espresso typography against foam and latte backgrounds ensures effortless legibility in bright morning sunlight or dim cafe interiors.

## Colors

The palette draws directly from the espresso bar, pairing rich roasted tones with creamy dairy neutrals in a `light` default color mode.

- **Primary (`#2C1810` — Deep Espresso):** Used for primary headlines, high-contrast body text, primary action buttons, and active navigation states.
- **Secondary (`#C68B59` — Warm Caramel):** Reserved for key accents, loyalty badges, active category highlights, and call-to-action emphasis.
- **Tertiary (`#4A2C2A` — Roasted Mocha):** Supports secondary headings, subtle icon fills, and interactive hover/pressed states.
- **Neutral (`#F5EBE0` — Creamy Latte) & Canvas (`#FAF6F2` — Off-White Foam):** `#FAF6F2` serves as the primary application background, while `#F5EBE0` elevates cards, input fields, and grouped list containers without needing heavy borders.

Maintain a minimum 4.5:1 contrast ratio for all pricing, body copy, and category tags by pairing `#2C1810` or `#4A2C2A` text over `#FAF6F2` and `#F5EBE0` surfaces.

## Typography

The typographic pairing balances friendly, contemporary character with crisp scannability for menus, modifiers, and pricing.

- **Headlines (`Plus Jakarta Sans`):** Used for screen titles, featured drink names, and section headers. Its soft geometric curves echo the warmth of the brand while tight negative tracking keeps display text compact on mobile viewports.
- **Body & Labels (`Manrope`):** Used for drink descriptions, customization options, pricing, and category tags. Manrope's open counters and balanced proportions ensure tabular numbers and small metadata remain effortlessly legible.
- **Responsive Scaling:** Use `headline-lg-mobile` (`28px`) on compact phone screens instead of `headline-lg` (`32px`) to prevent awkward line wrapping on long beverage names.

## Layout & Spacing

This design system uses a **Fluid grid** tailored for mobile-first thumb reachability, scaling gracefully to tablet and desktop viewports.

- **Mobile (< 640px):** A 4-column fluid grid with `1rem` (`gutter`) between columns and `1.25rem` (`margin`) outer canvas margins. Menu cards typically span 2 columns (2-up grid) or 4 columns (full-width featured cards).
- **Tablet (640px – 1024px):** Expands to an 8-column fluid grid with `1.5rem` outer margins, allowing 3-column or 4-column menu grids.
- **Desktop (> 1024px):** Uses a 12-column fluid grid constrained within a comfortable reading container, with `2rem` outer margins.

Use the `space-*` scale consistently: `space-xs` (`0.25rem`) for tight icon-to-label gaps, `space-sm` (`0.5rem`) for stacked metadata, `space-md` (`1rem`) for internal card padding, `space-lg` (`1.5rem`) between distinct content sections, and `space-xl` (`2rem`) for major vertical breaks.

## Elevation & Depth

Visual hierarchy is achieved through a combination of **Tonal layers** and **Ambient shadows** tinted with warm espresso rather than cold black.

- **Surface Hierarchy:** The base canvas uses Off-White Foam (`#FAF6F2`), while elevated cards, bottom sheets, and grouped containers step up to Creamy Latte (`#F5EBE0`) or crisp warm white (`#FFFFFF`) for featured items.
- **Warm Ambient Shadows:** Interactive cards and floating action bars use extra-diffused shadows tinted with Deep Espresso (`rgba(44, 24, 16, 0.08)`), featuring a soft vertical offset (`4px` to `8px`) and generous blur (`16px` to `24px`).
- **No Harsh Borders:** Avoid heavy `1px` solid outlines. When subtle separation is needed—such as between list items—use a `1px` divider in a low-opacity mocha tint (`rgba(74, 44, 42, 0.10)`).

## Shapes

A **Rounded** (`2`) shape language softens every touchpoint, mirroring the organic curves of ceramic cups and latte art.

- **Standard Elements (`0.5rem`):** Input fields, checkboxes, and small badges use `0.5rem` corner radii.
- **Cards & Containers (`1rem` / `rounded-lg`):** Menu item cards, order summary blocks, and modal sheets use `1rem` roundedness for a plush, inviting feel.
- **Hero & Pill Elements (`1.5rem` / `rounded-xl`):** Featured promotional banners, primary CTA buttons, and category filter chips use `1.5rem` or full-pill radii to invite tactile tapping.

## Components

- **Buttons:** Primary buttons use Deep Espresso (`#2C1810`) backgrounds with Off-White Foam (`#FAF6F2`) text, `1.5rem` pill-like corners, and `label-lg` typography. Secondary buttons use Creamy Latte (`#F5EBE0`) fills with Roasted Mocha (`#4A2C2A`) text.
- **Category Tags & Chips:** Filter chips use `1.5rem` pill shapes. Unselected chips sit on `#F5EBE0` with `#4A2C2A` text; active chips shift to Warm Caramel (`#C68B59`) or Deep Espresso (`#2C1810`) with high-contrast light text.
- **Cards:** Menu cards feature `1rem` (`rounded-lg`) corners, `space-md` (`1rem`) internal padding, and subtle espresso-tinted ambient shadows. Beverage imagery sits cleanly at the top, followed by `title-lg` drink names, `body-sm` tasting notes, and high-contrast `title-md` pricing.
- **Lists:** Customization lists (milk options, syrups, sizes) use generous `space-md` vertical padding and subtle `rgba(74, 44, 42, 0.10)` dividers.
- **Checkboxes & Radio Buttons:** Use `0.5rem` rounded squares for multi-select add-ons and circles for single-select sizes, filling with Warm Caramel (`#C68B59`) or Deep Espresso (`#2C1810`) when active.
- **Input Fields:** Search bars and promo code inputs use `#F5EBE0` backgrounds, `0.5rem` corners, and `#4A2C2A` placeholder text, gaining a subtle `1.5px` `#C68B59` ring on focus.
- **Order Tray / Floating Cart Bar:** A persistent bottom bar in Deep Espresso (`#2C1810`) with `#FAF6F2` text, displaying item count and total price clearly above the navigation bar.