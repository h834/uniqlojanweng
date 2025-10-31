package c6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import h2.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import u5.n;
import x5.m;
import x5.o;
import z5.b;

/* compiled from: TextLayer.java */
/* loaded from: classes.dex */
public final class i extends c6.b {
    public final b A;
    public final HashMap B;
    public final w.e<String> C;
    public final m D;
    public final u5.i E;
    public final u5.c F;
    public final x5.f G;
    public o H;
    public final x5.f I;
    public o J;
    public final x5.c K;
    public o L;
    public final x5.c M;
    public o N;
    public o O;

    /* renamed from: w, reason: collision with root package name */
    public final StringBuilder f7201w;

    /* renamed from: x, reason: collision with root package name */
    public final RectF f7202x;

    /* renamed from: y, reason: collision with root package name */
    public final Matrix f7203y;

    /* renamed from: z, reason: collision with root package name */
    public final a f7204z;

    /* compiled from: TextLayer.java */
    /* loaded from: classes.dex */
    public class a extends Paint {
        public a() {
            super(1);
            setStyle(Paint.Style.FILL);
        }
    }

    /* compiled from: TextLayer.java */
    /* loaded from: classes.dex */
    public class b extends Paint {
        public b() {
            super(1);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* compiled from: TextLayer.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7205a;

        static {
            int[] iArr = new int[b.a.values().length];
            f7205a = iArr;
            try {
                iArr[b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7205a[b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7205a[b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public i(u5.i iVar, e eVar) {
        super(iVar, eVar);
        a6.b bVar;
        a6.b bVar2;
        a6.a aVar;
        a6.a aVar2;
        this.f7201w = new StringBuilder(2);
        this.f7202x = new RectF();
        this.f7203y = new Matrix();
        this.f7204z = new a();
        this.A = new b();
        this.B = new HashMap();
        this.C = new w.e<>();
        this.E = iVar;
        this.F = eVar.f7177b;
        m mVar = new m((List) eVar.f7191q.f6727b);
        this.D = mVar;
        mVar.a(this);
        e(mVar);
        y.c cVar = eVar.f7192r;
        if (cVar != null && (aVar2 = (a6.a) cVar.f36410a) != null) {
            x5.a<?, ?> b9 = aVar2.b();
            this.G = (x5.f) b9;
            b9.a(this);
            e(b9);
        }
        if (cVar != null && (aVar = (a6.a) cVar.f36411b) != null) {
            x5.a<?, ?> b10 = aVar.b();
            this.I = (x5.f) b10;
            b10.a(this);
            e(b10);
        }
        if (cVar != null && (bVar2 = (a6.b) cVar.f36412c) != null) {
            x5.a<?, ?> b11 = bVar2.b();
            this.K = (x5.c) b11;
            b11.a(this);
            e(b11);
        }
        if (cVar != null && (bVar = (a6.b) cVar.f36413d) != null) {
            x5.a<?, ?> b12 = bVar.b();
            this.M = (x5.c) b12;
            b12.a(this);
            e(b12);
        }
    }

    public static void q(b.a aVar, Canvas canvas, float f10) {
        int i10 = c.f7205a[aVar.ordinal()];
        if (i10 != 2) {
            if (i10 == 3) {
                canvas.translate((-f10) / 2.0f, 0.0f);
                return;
            }
            return;
        }
        canvas.translate(-f10, 0.0f);
    }

    public static void r(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void s(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // c6.b, z5.f
    public final void c(h6.c cVar, Object obj) {
        super.c(cVar, obj);
        if (obj == n.f32128a) {
            o oVar = this.H;
            if (oVar != null) {
                n(oVar);
            }
            if (cVar == null) {
                this.H = null;
                return;
            }
            o oVar2 = new o(cVar, null);
            this.H = oVar2;
            oVar2.a(this);
            e(this.H);
            return;
        }
        if (obj == n.f32129b) {
            o oVar3 = this.J;
            if (oVar3 != null) {
                n(oVar3);
            }
            if (cVar == null) {
                this.J = null;
                return;
            }
            o oVar4 = new o(cVar, null);
            this.J = oVar4;
            oVar4.a(this);
            e(this.J);
            return;
        }
        if (obj == n.f32141o) {
            o oVar5 = this.L;
            if (oVar5 != null) {
                n(oVar5);
            }
            if (cVar == null) {
                this.L = null;
                return;
            }
            o oVar6 = new o(cVar, null);
            this.L = oVar6;
            oVar6.a(this);
            e(this.L);
            return;
        }
        if (obj == n.f32142p) {
            o oVar7 = this.N;
            if (oVar7 != null) {
                n(oVar7);
            }
            if (cVar == null) {
                this.N = null;
                return;
            }
            o oVar8 = new o(cVar, null);
            this.N = oVar8;
            oVar8.a(this);
            e(this.N);
            return;
        }
        if (obj == n.B) {
            o oVar9 = this.O;
            if (oVar9 != null) {
                n(oVar9);
            }
            if (cVar == null) {
                this.O = null;
                return;
            }
            o oVar10 = new o(cVar, null);
            this.O = oVar10;
            oVar10.a(this);
            e(this.O);
        }
    }

    @Override // c6.b, w5.d
    public final void d(RectF rectF, Matrix matrix, boolean z10) {
        super.d(rectF, matrix, z10);
        u5.c cVar = this.F;
        rectF.set(0.0f, 0.0f, cVar.f32058j.width(), cVar.f32058j.height());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6.b
    public final void k(Canvas canvas, Matrix matrix, int i10) {
        boolean z10;
        int intValue;
        boolean z11;
        y5.a aVar;
        int i11;
        float f10;
        Typeface typeface;
        float f11;
        boolean z12;
        List list;
        String str;
        float floatValue;
        boolean z13;
        int i12;
        int i13;
        b.a aVar2;
        String str2;
        u5.i iVar;
        List list2;
        b bVar;
        a aVar3;
        z5.b bVar2;
        int i14;
        float floatValue2;
        b bVar3;
        a aVar4;
        int i15;
        u5.c cVar;
        canvas.save();
        u5.i iVar2 = this.E;
        if (iVar2.f32080b.f32056g.f() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            canvas.setMatrix(matrix);
        }
        z5.b f12 = this.D.f();
        u5.c cVar2 = this.F;
        z5.c cVar3 = cVar2.f32054e.get(f12.f38049b);
        if (cVar3 == null) {
            canvas.restore();
            return;
        }
        o oVar = this.H;
        a aVar5 = this.f7204z;
        if (oVar != null) {
            aVar5.setColor(((Integer) oVar.f()).intValue());
        } else {
            x5.f fVar = this.G;
            if (fVar != null) {
                aVar5.setColor(((Integer) fVar.f()).intValue());
            } else {
                aVar5.setColor(f12.h);
            }
        }
        o oVar2 = this.J;
        b bVar4 = this.A;
        if (oVar2 != null) {
            bVar4.setColor(((Integer) oVar2.f()).intValue());
        } else {
            x5.f fVar2 = this.I;
            if (fVar2 != null) {
                bVar4.setColor(((Integer) fVar2.f()).intValue());
            } else {
                bVar4.setColor(f12.f38055i);
            }
        }
        x5.a<Integer, Integer> aVar6 = this.u.f35168j;
        if (aVar6 == null) {
            intValue = 100;
        } else {
            intValue = aVar6.f().intValue();
        }
        int i16 = (intValue * 255) / 100;
        aVar5.setAlpha(i16);
        bVar4.setAlpha(i16);
        o oVar3 = this.L;
        if (oVar3 != null) {
            bVar4.setStrokeWidth(((Float) oVar3.f()).floatValue());
        } else {
            x5.c cVar4 = this.K;
            if (cVar4 != null) {
                bVar4.setStrokeWidth(cVar4.f().floatValue());
            } else {
                bVar4.setStrokeWidth(g6.g.c() * f12.f38056j * g6.g.d(matrix));
            }
        }
        if (iVar2.f32080b.f32056g.f() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        x5.c cVar5 = this.M;
        int i17 = f12.f38052e;
        boolean z14 = f12.f38057k;
        b.a aVar7 = f12.f38051d;
        float f13 = f12.f38053f;
        int i18 = i17;
        float f14 = f12.f38050c;
        String str3 = f12.f38048a;
        b bVar5 = bVar4;
        String str4 = cVar3.f38059b;
        String str5 = cVar3.f38058a;
        if (z11) {
            o oVar4 = this.O;
            if (oVar4 != null) {
                f14 = ((Float) oVar4.f()).floatValue();
            }
            float f15 = f14 / 100.0f;
            a aVar8 = aVar5;
            float d5 = g6.g.d(matrix);
            float c10 = g6.g.c() * f13;
            List asList = Arrays.asList(str3.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
            int size = asList.size();
            int i19 = 0;
            while (i19 < size) {
                String str6 = (String) asList.get(i19);
                List list3 = asList;
                boolean z15 = z14;
                float f16 = 0.0f;
                int i20 = 0;
                while (i20 < str6.length()) {
                    z5.b bVar6 = f12;
                    u5.i iVar3 = iVar2;
                    z5.d dVar = (z5.d) cVar2.f32056g.d(z5.d.a(str6.charAt(i20), str5, str4), null);
                    if (dVar == null) {
                        cVar = cVar2;
                        i15 = i19;
                    } else {
                        i15 = i19;
                        cVar = cVar2;
                        f16 = (float) ((dVar.f38062c * f15 * g6.g.c() * d5) + f16);
                    }
                    i20++;
                    f12 = bVar6;
                    iVar2 = iVar3;
                    i19 = i15;
                    cVar2 = cVar;
                }
                u5.i iVar4 = iVar2;
                z5.b bVar7 = f12;
                u5.c cVar6 = cVar2;
                int i21 = i19;
                canvas.save();
                q(aVar7, canvas, f16);
                canvas.translate(0.0f, (i21 * c10) - (((size - 1) * c10) / 2.0f));
                int i22 = 0;
                while (i22 < str6.length()) {
                    u5.c cVar7 = cVar6;
                    z5.d dVar2 = (z5.d) cVar7.f32056g.d(z5.d.a(str6.charAt(i22), str5, str4), null);
                    if (dVar2 == null) {
                        aVar2 = aVar7;
                        cVar6 = cVar7;
                        i13 = size;
                        str2 = str6;
                        i14 = i18;
                        bVar = bVar5;
                        aVar3 = aVar8;
                        bVar2 = bVar7;
                        iVar = iVar4;
                    } else {
                        HashMap hashMap = this.B;
                        if (hashMap.containsKey(dVar2)) {
                            list2 = (List) hashMap.get(dVar2);
                            aVar2 = aVar7;
                            cVar6 = cVar7;
                            i13 = size;
                            str2 = str6;
                            iVar = iVar4;
                        } else {
                            List<b6.n> list4 = dVar2.f38060a;
                            int size2 = list4.size();
                            cVar6 = cVar7;
                            ArrayList arrayList = new ArrayList(size2);
                            i13 = size;
                            int i23 = 0;
                            while (i23 < size2) {
                                arrayList.add(new w5.c(iVar4, this, list4.get(i23)));
                                i23++;
                                str6 = str6;
                                list4 = list4;
                                aVar7 = aVar7;
                            }
                            aVar2 = aVar7;
                            str2 = str6;
                            iVar = iVar4;
                            hashMap.put(dVar2, arrayList);
                            list2 = arrayList;
                        }
                        int i24 = 0;
                        while (i24 < list2.size()) {
                            Path g4 = ((w5.c) list2.get(i24)).g();
                            g4.computeBounds(this.f7202x, false);
                            Matrix matrix2 = this.f7203y;
                            matrix2.set(matrix);
                            z5.b bVar8 = bVar7;
                            List list5 = list2;
                            matrix2.preTranslate(0.0f, (-bVar8.f38054g) * g6.g.c());
                            matrix2.preScale(f15, f15);
                            g4.transform(matrix2);
                            if (z15) {
                                aVar4 = aVar8;
                                s(g4, aVar4, canvas);
                                bVar3 = bVar5;
                                s(g4, bVar3, canvas);
                            } else {
                                bVar3 = bVar5;
                                aVar4 = aVar8;
                                s(g4, bVar3, canvas);
                                s(g4, aVar4, canvas);
                            }
                            i24++;
                            aVar8 = aVar4;
                            bVar5 = bVar3;
                            list2 = list5;
                            bVar7 = bVar8;
                        }
                        bVar = bVar5;
                        aVar3 = aVar8;
                        bVar2 = bVar7;
                        float c11 = g6.g.c() * ((float) dVar2.f38062c) * f15 * d5;
                        i14 = i18;
                        float f17 = i14 / 10.0f;
                        o oVar5 = this.N;
                        if (oVar5 != null) {
                            floatValue2 = ((Float) oVar5.f()).floatValue();
                        } else {
                            if (cVar5 != null) {
                                floatValue2 = cVar5.f().floatValue();
                            }
                            canvas.translate((f17 * d5) + c11, 0.0f);
                        }
                        f17 += floatValue2;
                        canvas.translate((f17 * d5) + c11, 0.0f);
                    }
                    i22++;
                    iVar4 = iVar;
                    i18 = i14;
                    aVar8 = aVar3;
                    bVar5 = bVar;
                    bVar7 = bVar2;
                    size = i13;
                    str6 = str2;
                    aVar7 = aVar2;
                }
                canvas.restore();
                f12 = bVar7;
                z14 = z15;
                cVar2 = cVar6;
                asList = list3;
                i19 = i21 + 1;
                iVar2 = iVar4;
                aVar7 = aVar7;
            }
        } else {
            b.a aVar9 = aVar7;
            float d10 = g6.g.d(matrix);
            if (iVar2.getCallback() == null) {
                aVar = null;
            } else {
                if (iVar2.f32089s == null) {
                    iVar2.f32089s = new y5.a(iVar2.getCallback());
                }
                aVar = iVar2.f32089s;
            }
            if (aVar != null) {
                j0 j0Var = aVar.f36653a;
                j0Var.f15336b = str5;
                j0Var.f15337c = str4;
                HashMap hashMap2 = aVar.f36654b;
                Typeface typeface2 = (Typeface) hashMap2.get(j0Var);
                if (typeface2 != null) {
                    i11 = i18;
                    typeface = typeface2;
                    f10 = d10;
                } else {
                    f10 = d10;
                    HashMap hashMap3 = aVar.f36655c;
                    Typeface typeface3 = (Typeface) hashMap3.get(str5);
                    if (typeface3 != null) {
                        typeface = typeface3;
                        i11 = i18;
                    } else {
                        i11 = i18;
                        typeface = Typeface.createFromAsset(aVar.f36656d, "fonts/" + str5 + aVar.f36657e);
                        hashMap3.put(str5, typeface);
                    }
                    boolean contains = str4.contains("Italic");
                    boolean contains2 = str4.contains("Bold");
                    if (contains && contains2) {
                        i12 = 3;
                    } else if (contains) {
                        i12 = 2;
                    } else if (contains2) {
                        i12 = 1;
                    } else {
                        i12 = 0;
                    }
                    if (typeface.getStyle() != i12) {
                        typeface = Typeface.create(typeface, i12);
                    }
                    hashMap2.put(j0Var, typeface);
                }
            } else {
                i11 = i18;
                f10 = d10;
                typeface = null;
            }
            if (typeface != null) {
                aVar5.setTypeface(typeface);
                o oVar6 = this.O;
                if (oVar6 != null) {
                    f11 = ((Float) oVar6.f()).floatValue();
                } else {
                    f11 = f14;
                }
                aVar5.setTextSize(g6.g.c() * f11);
                bVar5.setTypeface(aVar5.getTypeface());
                bVar5.setTextSize(aVar5.getTextSize());
                float c12 = g6.g.c() * f13;
                List asList2 = Arrays.asList(str3.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
                int size3 = asList2.size();
                int i25 = 0;
                while (i25 < size3) {
                    String str7 = (String) asList2.get(i25);
                    b.a aVar10 = aVar9;
                    q(aVar10, canvas, bVar5.measureText(str7));
                    canvas.translate(0.0f, (i25 * c12) - (((size3 - 1) * c12) / 2.0f));
                    int i26 = 0;
                    while (i26 < str7.length()) {
                        int codePointAt = str7.codePointAt(i26);
                        int charCount = Character.charCount(codePointAt) + i26;
                        while (charCount < str7.length()) {
                            int codePointAt2 = str7.codePointAt(charCount);
                            if (Character.getType(codePointAt2) != 16 && Character.getType(codePointAt2) != 27 && Character.getType(codePointAt2) != 6 && Character.getType(codePointAt2) != 28 && Character.getType(codePointAt2) != 19) {
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            if (!z13) {
                                break;
                            }
                            charCount += Character.charCount(codePointAt2);
                            codePointAt = (codePointAt * 31) + codePointAt2;
                        }
                        long j10 = codePointAt;
                        w.e<String> eVar = this.C;
                        if (eVar.f33675a) {
                            eVar.d();
                        }
                        float f18 = c12;
                        if (a7.g.C(eVar.f33676b, eVar.f33678d, j10) >= 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            str = (String) eVar.e(j10, null);
                            list = asList2;
                        } else {
                            StringBuilder sb2 = this.f7201w;
                            sb2.setLength(0);
                            int i27 = i26;
                            while (i27 < charCount) {
                                List list6 = asList2;
                                int codePointAt3 = str7.codePointAt(i27);
                                sb2.appendCodePoint(codePointAt3);
                                i27 += Character.charCount(codePointAt3);
                                asList2 = list6;
                            }
                            list = asList2;
                            String sb3 = sb2.toString();
                            eVar.g(j10, sb3);
                            str = sb3;
                        }
                        i26 += str.length();
                        if (z14) {
                            r(str, aVar5, canvas);
                            r(str, bVar5, canvas);
                        } else {
                            r(str, bVar5, canvas);
                            r(str, aVar5, canvas);
                        }
                        float measureText = aVar5.measureText(str, 0, 1);
                        int i28 = i11;
                        float f19 = i28 / 10.0f;
                        o oVar7 = this.N;
                        if (oVar7 != null) {
                            floatValue = ((Float) oVar7.f()).floatValue();
                        } else if (cVar5 != null) {
                            floatValue = cVar5.f().floatValue();
                        } else {
                            canvas.translate((f19 * f10) + measureText, 0.0f);
                            i11 = i28;
                            c12 = f18;
                            asList2 = list;
                        }
                        f19 += floatValue;
                        canvas.translate((f19 * f10) + measureText, 0.0f);
                        i11 = i28;
                        c12 = f18;
                        asList2 = list;
                    }
                    canvas.setMatrix(matrix);
                    i25++;
                    aVar9 = aVar10;
                    c12 = c12;
                    asList2 = asList2;
                }
            }
        }
        canvas.restore();
    }
}
