// Cap kota. Setiap gambar mewakili ciri khas kotanya.
"use strict";

const GAMBAR_CAP = {
  Merak: '<path d="M26 58h48l-7 11H34z"/><path d="M34 58V46h30v12M42 46V36h12v10"/><path d="M22 76q7-5 14 0t14 0 14 0 14 0"/>',
  Tangerang: '<path class="pejal" d="M77 41c2-2 2-5-1-5-3-1-6 0-9 2l-9 6-22-6-5 3 17 10-9 7-8-2-3 2 9 6 4 9 3-1 1-8 9-6 3 19 4-3 2-21z"/>',
  Jakarta: '<path d="M30 74h40M35 68h30l-4-6H39zM45 62l3-28h4l3 28M43 34h14"/><path class="pejal" d="M50 20c5 6 5 10 0 13-5-3-5-7 0-13z"/>',
  Bandung: '<path d="M24 72h52M29 72V54h42v18M29 54l21-12 21 12M50 42V26M46 30h8"/><path d="M37 72V61h6v11M57 72V61h6v11"/>',
  Cirebon: '<path d="M26 62q-4-12 8-13 2-13 15-11 12-6 17 6 12 0 9 12-2 8-10 6H34q-7 1-8 0z"/><path d="M36 55q0-7 7-6t5 7M52 49q8-3 9 4t-6 6"/><path d="M34 70h32"/>',
  Purwokerto: '<path d="M22 72l22-38q3-3 6 0t6 0l22 38z"/><path d="M39 43l5 5 5-4 5 5 5-5"/><path d="M50 30q-5-5 0-9"/>',
  Semarang: '<path d="M25 73V46l25-17 25 17v27z"/><path d="M33 73V59q5-8 10 0v14M57 73V59q-0-0 0 0 5-8 10 0v14M45 73V57q5-8 10 0v16"/><path d="M34 47h32"/>',
  Yogyakarta: '<path d="M32 74h36M37 74v-9h26v9M41 65V50h18v15M44 50l6-26 6 26"/><path d="M44 41h12"/>',
  Solo: '<path d="M50 50q-16-8-16-20 12 0 16 20zM50 50q16-8 16-20-12 0-16 20zM50 50q-16 8-16 20 12 0 16-20zM50 50q16 8 16 20-12 0-16-20z"/><circle cx="50" cy="50" r="3.500" class="pejal"/><path d="M50 22l4 4-4 4-4-4zM50 70l4 4-4 4-4-4zM26 50l4-4 4 4-4 4zM66 50l4-4 4 4-4 4z"/>',
  Madiun: '<path d="M33 30q0-6 6-6h22q6 0 6 6v30q0 6-6 6H39q-6 0-6-6z"/><path d="M39 32h22v14H39zM38 66l-7 10M62 66l7 10M36 72h28"/><circle cx="41" cy="56" r="2.500" class="pejal"/><circle cx="59" cy="56" r="2.500" class="pejal"/>',
  Surabaya: '<path d="M20 66h60M34 66V26M66 66V26M34 28L20 60M34 28l15 30M66 28L51 58M66 28l14 32M34 36l-8 24M34 36l9 24M66 36l-9 24M66 36l8 24"/><path d="M24 74q6-4 13 0t13 0 13 0 13 0"/>',
  Malang: '<path d="M50 38q-8-6-16 0-8 8-3 22 5 13 13 13 4 0 6-2 2 2 6 2 8 0 13-13 5-14-3-22-8-6-16 0z"/><path d="M50 38q-1-8 3-13M53 31q8-8 14-3-5 8-14 3"/>',
  Jember: '<path d="M30 72Q24 40 62 24q12 32-20 46-6 2-12 2z"/><path d="M30 72q10-26 26-38M40 55l-5-11M47 46l-3-12M39 58h13M46 48h13"/>',
  Banyuwangi: '<path d="M22 74h56L66 52H34z"/><path class="pejal" d="M50 20c9 11 13 17 11 25-1 6-6 9-11 9s-10-3-11-9c-1-5 2-9 5-13 1 4 2 6 4 7 2-6 3-12 2-19z"/>',
};

function gambarCap(kota, no) {
  const id = "ling" + no, tahap = no <= 4 ? 1 : no <= 10 ? 2 : no <= 12 ? 3 : 4, miring = [-9, 6, -4, 11, -7, 5][no % 6];
  return `<svg class="cap t${tahap}" viewBox="0 0 140 140" role="img" aria-label="Cap ${kota}" style="rotate:${miring}deg">
    <defs><path id="${id}" d="M20 70a50 50 0 0 1 100 0"/><path id="${id}b" d="M13 70a57 57 0 0 0 114 0"/></defs>
    <circle cx="70" cy="70" r="66" stroke-width="3.500"/><circle cx="70" cy="70" r="61" stroke-width="1.300"/><circle cx="70" cy="70" r="43" stroke-width="1.800"/>
    <text font-size="13.500" letter-spacing="1.500"><textPath href="#${id}" startOffset="50%" text-anchor="middle">${kota}</textPath></text>
    <text font-size="9.500" letter-spacing=".6"><textPath href="#${id}b" startOffset="50%" text-anchor="middle">Pertemuan ${no}</textPath></text>
    <g transform="translate(30 30) scale(.8)" stroke-width="3">${GAMBAR_CAP[kota]}</g>
  </svg>`;
}
