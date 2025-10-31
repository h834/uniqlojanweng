package c4;

import android.text.TextUtils;
import androidx.media3.common.ParserException;
import androidx.media3.extractor.text.SubtitleDecoderException;
import d2.k;
import d2.q;
import d2.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttDecoder.java */
/* loaded from: classes.dex */
public final class f extends u3.c {

    /* renamed from: m, reason: collision with root package name */
    public final q f7134m = new q();

    /* renamed from: n, reason: collision with root package name */
    public final b f7135n = new b();

    /* JADX WARN: Code restructure failed: missing block: B:207:0x037f, code lost:
    
        r2.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x00fe, code lost:
    
        if (")".equals(c4.b.b(r6, r11)) == false) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x034c  */
    @Override // u3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u3.d h(byte[] bArr, int i10, boolean z10) {
        int i11;
        d dVar;
        String str;
        int i12;
        int i13;
        String sb2;
        char c10;
        boolean z11;
        boolean z12;
        int i14;
        f fVar = this;
        q qVar = fVar.f7134m;
        qVar.E(bArr, i10);
        ArrayList arrayList = new ArrayList();
        try {
            g.d(qVar);
            do {
            } while (!TextUtils.isEmpty(qVar.g()));
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int i15 = -1;
                int i16 = 0;
                char c11 = 65535;
                int i17 = 0;
                while (true) {
                    i11 = 1;
                    if (c11 != 65535) {
                        break;
                    }
                    i17 = qVar.f11344b;
                    String g4 = qVar.g();
                    if (g4 == null) {
                        c11 = 0;
                    } else if ("STYLE".equals(g4)) {
                        c11 = 2;
                    } else if (g4.startsWith("NOTE")) {
                        c11 = 1;
                    } else {
                        c11 = 3;
                    }
                }
                qVar.G(i17);
                if (c11 != 0) {
                    if (c11 == 1) {
                        do {
                        } while (!TextUtils.isEmpty(qVar.g()));
                    } else {
                        if (c11 == 2) {
                            if (arrayList2.isEmpty()) {
                                qVar.g();
                                b bVar = fVar.f7135n;
                                StringBuilder sb3 = bVar.f7091b;
                                sb3.setLength(0);
                                int i18 = qVar.f11344b;
                                do {
                                } while (!TextUtils.isEmpty(qVar.g()));
                                byte[] bArr2 = qVar.f11343a;
                                int i19 = qVar.f11344b;
                                q qVar2 = bVar.f7090a;
                                qVar2.E(bArr2, i19);
                                qVar2.G(i18);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    b.c(qVar2);
                                    if (qVar2.f11345c - qVar2.f11344b >= 5 && "::cue".equals(qVar2.s(5))) {
                                        int i20 = qVar2.f11344b;
                                        String b9 = b.b(qVar2, sb3);
                                        if (b9 != null) {
                                            if ("{".equals(b9)) {
                                                qVar2.G(i20);
                                                str = "";
                                            } else if ("(".equals(b9)) {
                                                int i21 = qVar2.f11344b;
                                                int i22 = qVar2.f11345c;
                                                int i23 = i16;
                                                while (i21 < i22 && i23 == 0) {
                                                    int i24 = i21 + 1;
                                                    if (((char) qVar2.f11343a[i21]) == ')') {
                                                        i14 = i11;
                                                    } else {
                                                        i14 = i16;
                                                    }
                                                    i23 = i14;
                                                    i21 = i24;
                                                }
                                                str = qVar2.s((i21 - 1) - qVar2.f11344b).trim();
                                            } else {
                                                str = null;
                                            }
                                            if (str == null || !"{".equals(b.b(qVar2, sb3))) {
                                                break;
                                            }
                                            c cVar = new c();
                                            if (!"".equals(str)) {
                                                int indexOf = str.indexOf(91);
                                                if (indexOf != i15) {
                                                    Matcher matcher = b.f7088c.matcher(str.substring(indexOf));
                                                    if (matcher.matches()) {
                                                        String group = matcher.group(i11);
                                                        group.getClass();
                                                        cVar.f7095d = group;
                                                    }
                                                    str = str.substring(i16, indexOf);
                                                }
                                                int i25 = y.f11361a;
                                                String[] split = str.split("\\.", i15);
                                                String str2 = split[i16];
                                                int indexOf2 = str2.indexOf(35);
                                                if (indexOf2 != i15) {
                                                    cVar.f7093b = str2.substring(i16, indexOf2);
                                                    cVar.f7092a = str2.substring(indexOf2 + 1);
                                                } else {
                                                    cVar.f7093b = str2;
                                                }
                                                if (split.length > i11) {
                                                    int length = split.length;
                                                    if (length <= split.length) {
                                                        z12 = i11;
                                                    } else {
                                                        z12 = i16;
                                                    }
                                                    ac.g.c(z12);
                                                    cVar.f7094c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, i11, length)));
                                                }
                                            }
                                            int i26 = i16;
                                            String str3 = null;
                                            while (i26 == 0) {
                                                int i27 = qVar2.f11344b;
                                                str3 = b.b(qVar2, sb3);
                                                if (str3 != null && !"}".equals(str3)) {
                                                    i12 = i16;
                                                } else {
                                                    i12 = i11;
                                                }
                                                if (i12 == 0) {
                                                    qVar2.G(i27);
                                                    b.c(qVar2);
                                                    String a10 = b.a(qVar2, sb3);
                                                    if (!"".equals(a10) && ":".equals(b.b(qVar2, sb3))) {
                                                        b.c(qVar2);
                                                        StringBuilder sb4 = new StringBuilder();
                                                        boolean z13 = false;
                                                        while (true) {
                                                            if (!z13) {
                                                                int i28 = qVar2.f11344b;
                                                                boolean z14 = z13;
                                                                String b10 = b.b(qVar2, sb3);
                                                                if (b10 == null) {
                                                                    sb2 = null;
                                                                    break;
                                                                }
                                                                if (!"}".equals(b10) && !";".equals(b10)) {
                                                                    sb4.append(b10);
                                                                    z13 = z14;
                                                                } else {
                                                                    qVar2.G(i28);
                                                                    z13 = true;
                                                                }
                                                            } else {
                                                                sb2 = sb4.toString();
                                                                break;
                                                            }
                                                        }
                                                        if (sb2 != null && !"".equals(sb2)) {
                                                            int i29 = qVar2.f11344b;
                                                            String b11 = b.b(qVar2, sb3);
                                                            if (!";".equals(b11)) {
                                                                if ("}".equals(b11)) {
                                                                    qVar2.G(i29);
                                                                }
                                                            }
                                                            if ("color".equals(a10)) {
                                                                cVar.f7097f = d2.c.a(sb2, true);
                                                                cVar.f7098g = true;
                                                            } else if ("background-color".equals(a10)) {
                                                                cVar.h = d2.c.a(sb2, true);
                                                                cVar.f7099i = true;
                                                            } else {
                                                                if ("ruby-position".equals(a10)) {
                                                                    if ("over".equals(sb2)) {
                                                                        cVar.f7106p = 1;
                                                                    } else if ("under".equals(sb2)) {
                                                                        cVar.f7106p = 2;
                                                                        i13 = 1;
                                                                        i11 = i13;
                                                                        i26 = i12;
                                                                        i16 = 0;
                                                                    }
                                                                } else if ("text-combine-upright".equals(a10)) {
                                                                    if (!"all".equals(sb2) && !sb2.startsWith("digits")) {
                                                                        z11 = false;
                                                                    } else {
                                                                        z11 = true;
                                                                    }
                                                                    cVar.f7107q = z11;
                                                                } else if ("text-decoration".equals(a10)) {
                                                                    if ("underline".equals(sb2)) {
                                                                        cVar.f7101k = 1;
                                                                        i13 = 1;
                                                                    }
                                                                } else if ("font-family".equals(a10)) {
                                                                    cVar.f7096e = fe.b.p(sb2);
                                                                } else if ("font-weight".equals(a10)) {
                                                                    if ("bold".equals(sb2)) {
                                                                        cVar.f7102l = 1;
                                                                    }
                                                                } else if ("font-style".equals(a10)) {
                                                                    if ("italic".equals(sb2)) {
                                                                        cVar.f7103m = 1;
                                                                    }
                                                                } else if ("font-size".equals(a10)) {
                                                                    Matcher matcher2 = b.f7089d.matcher(fe.b.p(sb2));
                                                                    if (!matcher2.matches()) {
                                                                        k.f("WebvttCssParser", "Invalid font-size: '" + sb2 + "'.");
                                                                    } else {
                                                                        String group2 = matcher2.group(2);
                                                                        group2.getClass();
                                                                        int hashCode = group2.hashCode();
                                                                        if (hashCode != 37) {
                                                                            if (hashCode != 3240) {
                                                                                if (hashCode == 3592 && group2.equals("px")) {
                                                                                    c10 = 2;
                                                                                    if (c10 == 0) {
                                                                                        i13 = 1;
                                                                                        if (c10 != 1) {
                                                                                            if (c10 == 2) {
                                                                                                cVar.f7104n = 1;
                                                                                            } else {
                                                                                                throw new IllegalStateException();
                                                                                            }
                                                                                        } else {
                                                                                            cVar.f7104n = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i13 = 1;
                                                                                        cVar.f7104n = 3;
                                                                                    }
                                                                                    String group3 = matcher2.group(i13);
                                                                                    group3.getClass();
                                                                                    cVar.f7105o = Float.parseFloat(group3);
                                                                                }
                                                                                c10 = 65535;
                                                                                if (c10 == 0) {
                                                                                }
                                                                                String group32 = matcher2.group(i13);
                                                                                group32.getClass();
                                                                                cVar.f7105o = Float.parseFloat(group32);
                                                                            } else {
                                                                                if (group2.equals("em")) {
                                                                                    c10 = 1;
                                                                                    if (c10 == 0) {
                                                                                    }
                                                                                    String group322 = matcher2.group(i13);
                                                                                    group322.getClass();
                                                                                    cVar.f7105o = Float.parseFloat(group322);
                                                                                }
                                                                                c10 = 65535;
                                                                                if (c10 == 0) {
                                                                                }
                                                                                String group3222 = matcher2.group(i13);
                                                                                group3222.getClass();
                                                                                cVar.f7105o = Float.parseFloat(group3222);
                                                                            }
                                                                        } else {
                                                                            if (group2.equals("%")) {
                                                                                c10 = 0;
                                                                                if (c10 == 0) {
                                                                                }
                                                                                String group32222 = matcher2.group(i13);
                                                                                group32222.getClass();
                                                                                cVar.f7105o = Float.parseFloat(group32222);
                                                                            }
                                                                            c10 = 65535;
                                                                            if (c10 == 0) {
                                                                            }
                                                                            String group322222 = matcher2.group(i13);
                                                                            group322222.getClass();
                                                                            cVar.f7105o = Float.parseFloat(group322222);
                                                                        }
                                                                        i11 = i13;
                                                                        i26 = i12;
                                                                        i16 = 0;
                                                                    }
                                                                }
                                                                i11 = i13;
                                                                i26 = i12;
                                                                i16 = 0;
                                                            }
                                                        }
                                                        i13 = 1;
                                                        i11 = i13;
                                                        i26 = i12;
                                                        i16 = 0;
                                                    }
                                                }
                                                i13 = i11;
                                                i11 = i13;
                                                i26 = i12;
                                                i16 = 0;
                                            }
                                            int i30 = i11;
                                            if ("}".equals(str3)) {
                                                arrayList3.add(cVar);
                                            }
                                            i11 = i30;
                                            i15 = -1;
                                            i16 = 0;
                                        }
                                    }
                                    str = null;
                                    if (str == null) {
                                        break;
                                    }
                                    break;
                                }
                            }
                            throw new SubtitleDecoderException("A style block was found after the first cue.");
                        }
                        if (c11 == 3) {
                            Pattern pattern = e.f7111a;
                            String g10 = qVar.g();
                            if (g10 == null) {
                                dVar = null;
                            } else {
                                Pattern pattern2 = e.f7111a;
                                Matcher matcher3 = pattern2.matcher(g10);
                                if (matcher3.matches()) {
                                    dVar = e.d(null, matcher3, qVar, arrayList);
                                } else {
                                    String g11 = qVar.g();
                                    if (g11 != null) {
                                        Matcher matcher4 = pattern2.matcher(g11);
                                        if (matcher4.matches()) {
                                            dVar = e.d(g10.trim(), matcher4, qVar, arrayList);
                                        }
                                    }
                                    dVar = null;
                                }
                            }
                            if (dVar != null) {
                                arrayList2.add(dVar);
                            }
                        }
                        fVar = this;
                    }
                } else {
                    return new h(arrayList2);
                }
            }
        } catch (ParserException e10) {
            throw new SubtitleDecoderException(e10);
        }
    }
}
