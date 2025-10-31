package l0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.lang.reflect.Array;
import mp.t;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ColorStateListInflaterCompat.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f21993a = new ThreadLocal<>();

    @NonNull
    public static ColorStateList a(@NonNull Resources resources, @NonNull XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlResourceParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0135  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList b(@NonNull Resources resources, @NonNull XmlResourceParser xmlResourceParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        ?? r92;
        int color;
        float f10;
        float f11;
        int attributeCount;
        int i10;
        boolean z10;
        int[] iArr;
        int i11;
        boolean z11;
        float min;
        float f12;
        float f13;
        float f14;
        float cbrt;
        float f15;
        int i12;
        int i13;
        TypedValue typedValue;
        int i14;
        ?? r02 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlResourceParser.getName();
        if (name.equals("selector")) {
            boolean z12 = 1;
            int depth2 = xmlResourceParser.getDepth() + 1;
            int[][] iArr2 = new int[20];
            int[] iArr3 = new int[20];
            int i15 = 0;
            int i16 = 0;
            while (true) {
                int next = xmlResourceParser.next();
                if (next == z12 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                    break;
                }
                if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                    int[] iArr4 = a7.g.f349i;
                    if (theme2 == null) {
                        r92 = r02.obtainAttributes(attributeSet2, iArr4);
                    } else {
                        r92 = theme2.obtainStyledAttributes(attributeSet2, iArr4, i15, i15);
                    }
                    int resourceId = r92.getResourceId(i15, -1);
                    if (resourceId != -1) {
                        ThreadLocal<TypedValue> threadLocal = f21993a;
                        TypedValue typedValue2 = threadLocal.get();
                        if (typedValue2 == null) {
                            typedValue = new TypedValue();
                            threadLocal.set(typedValue);
                        } else {
                            typedValue = typedValue2;
                        }
                        r02.getValue(resourceId, typedValue, z12);
                        int i17 = typedValue.type;
                        if (i17 >= 28 && i17 <= 31) {
                            i14 = z12;
                        } else {
                            i14 = i15;
                        }
                        if (i14 == 0) {
                            try {
                                color = a(r02, r02.getXml(resourceId), theme2).getDefaultColor();
                            } catch (Exception unused) {
                                color = r92.getColor(i15, -65281);
                            }
                            if (!r92.hasValue(z12)) {
                                f10 = r92.getFloat(z12, 1.0f);
                            } else if (r92.hasValue(3)) {
                                f10 = r92.getFloat(3, 1.0f);
                            } else {
                                f10 = 1.0f;
                            }
                            if (Build.VERSION.SDK_INT < 31 && r92.hasValue(2)) {
                                f11 = r92.getFloat(2, -1.0f);
                            } else {
                                f11 = r92.getFloat(4, -1.0f);
                            }
                            r92.recycle();
                            attributeCount = attributeSet.getAttributeCount();
                            int[] iArr5 = new int[attributeCount];
                            i10 = i15;
                            int i18 = i10;
                            while (i10 < attributeCount) {
                                int attributeNameResource = attributeSet2.getAttributeNameResource(i10);
                                if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                    int i19 = i18 + 1;
                                    if (!attributeSet2.getAttributeBooleanValue(i10, false)) {
                                        attributeNameResource = -attributeNameResource;
                                    }
                                    iArr5[i18] = attributeNameResource;
                                    i18 = i19;
                                }
                                i10++;
                            }
                            int[] trimStateSet = StateSet.trimStateSet(iArr5, i18);
                            float f16 = 0.0f;
                            float f17 = 100.0f;
                            if (f11 < 0.0f && f11 <= 100.0f) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (f10 != 1.0f && !z10) {
                                iArr = trimStateSet;
                                i11 = depth2;
                                z11 = true;
                            } else {
                                int j10 = fe.b.j((int) ((Color.alpha(color) * f10) + 0.5f), 0, 255);
                                if (!z10) {
                                    a a10 = a.a(color);
                                    l lVar = l.f22027k;
                                    float f18 = a10.f21988b;
                                    if (f18 >= 1.0d && Math.round(f11) > 0.0d && Math.round(f11) < 100.0d) {
                                        float f19 = a10.f21987a;
                                        if (f19 < 0.0f) {
                                            min = 0.0f;
                                        } else {
                                            min = Math.min(360.0f, f19);
                                        }
                                        float f20 = 0.0f;
                                        float f21 = f18;
                                        a aVar = null;
                                        boolean z13 = true;
                                        while (true) {
                                            if (Math.abs(f20 - f18) >= 0.4f) {
                                                float f22 = 1000.0f;
                                                float f23 = f16;
                                                float f24 = f17;
                                                float f25 = 1000.0f;
                                                a aVar2 = null;
                                                while (true) {
                                                    if (Math.abs(f23 - f24) > 0.01f) {
                                                        float f26 = ((f24 - f23) / 2.0f) + f23;
                                                        int c10 = a.b(f26, f21, min).c(l.f22027k);
                                                        float v4 = t.v(Color.red(c10));
                                                        float v10 = t.v(Color.green(c10));
                                                        float v11 = t.v(Color.blue(c10));
                                                        z11 = true;
                                                        float[] fArr = t.f23562h0[1];
                                                        f13 = 100.0f;
                                                        float f27 = ((v11 * fArr[2]) + ((v10 * fArr[1]) + (v4 * fArr[0]))) / 100.0f;
                                                        if (f27 <= 0.008856452f) {
                                                            cbrt = f27 * 903.2963f;
                                                            i11 = depth2;
                                                        } else {
                                                            i11 = depth2;
                                                            cbrt = (((float) Math.cbrt(f27)) * 116.0f) - 16.0f;
                                                        }
                                                        float abs = Math.abs(f11 - cbrt);
                                                        if (abs < 0.2f) {
                                                            a a11 = a.a(c10);
                                                            a b9 = a.b(a11.f21989c, a11.f21988b, min);
                                                            f15 = f26;
                                                            float f28 = a11.f21990d - b9.f21990d;
                                                            f12 = min;
                                                            float f29 = a11.f21991e - b9.f21991e;
                                                            float f30 = a11.f21992f - b9.f21992f;
                                                            double sqrt = Math.sqrt((f30 * f30) + (f29 * f29) + (f28 * f28));
                                                            iArr = trimStateSet;
                                                            float pow = (float) (Math.pow(sqrt, 0.63d) * 1.41d);
                                                            if (pow <= 1.0f) {
                                                                f25 = pow;
                                                                aVar2 = a11;
                                                                f22 = abs;
                                                            }
                                                        } else {
                                                            f15 = f26;
                                                            f12 = min;
                                                            iArr = trimStateSet;
                                                        }
                                                        f14 = 0.0f;
                                                        if (f22 == 0.0f && f25 == 0.0f) {
                                                            break;
                                                        }
                                                        if (cbrt < f11) {
                                                            f23 = f15;
                                                        } else {
                                                            f24 = f15;
                                                        }
                                                        f17 = 100.0f;
                                                        depth2 = i11;
                                                        min = f12;
                                                        int[] iArr6 = iArr;
                                                        f16 = 0.0f;
                                                        trimStateSet = iArr6;
                                                    } else {
                                                        i11 = depth2;
                                                        f12 = min;
                                                        f13 = f17;
                                                        z11 = true;
                                                        float f31 = f16;
                                                        iArr = trimStateSet;
                                                        f14 = f31;
                                                        break;
                                                    }
                                                }
                                                a aVar3 = aVar2;
                                                if (z13) {
                                                    if (aVar3 != null) {
                                                        color = aVar3.c(lVar);
                                                        break;
                                                    }
                                                    f21 = ((f18 - f20) / 2.0f) + f20;
                                                    z13 = false;
                                                } else {
                                                    if (aVar3 == null) {
                                                        f18 = f21;
                                                        f21 = f20;
                                                    } else {
                                                        aVar = aVar3;
                                                    }
                                                    f20 = f21;
                                                    f21 = ((f18 - f21) / 2.0f) + f21;
                                                }
                                                f17 = f13;
                                                depth2 = i11;
                                                min = f12;
                                                int[] iArr7 = iArr;
                                                f16 = f14;
                                                trimStateSet = iArr7;
                                            } else {
                                                iArr = trimStateSet;
                                                i11 = depth2;
                                                z11 = true;
                                                if (aVar == null) {
                                                    color = t.t(f11);
                                                } else {
                                                    color = aVar.c(lVar);
                                                }
                                            }
                                        }
                                    } else {
                                        iArr = trimStateSet;
                                        i11 = depth2;
                                        z11 = true;
                                        color = t.t(f11);
                                    }
                                } else {
                                    iArr = trimStateSet;
                                    i11 = depth2;
                                    z11 = true;
                                }
                                color = (16777215 & color) | (j10 << 24);
                            }
                            i12 = i16 + 1;
                            int i20 = 8;
                            if (i12 > iArr3.length) {
                                if (i16 <= 4) {
                                    i13 = 8;
                                } else {
                                    i13 = i16 * 2;
                                }
                                int[] iArr8 = new int[i13];
                                System.arraycopy(iArr3, 0, iArr8, 0, i16);
                                iArr3 = iArr8;
                            }
                            iArr3[i16] = color;
                            if (i12 > iArr2.length) {
                                Class<?> componentType = iArr2.getClass().getComponentType();
                                if (i16 > 4) {
                                    i20 = i16 * 2;
                                }
                                ?? r1 = (Object[]) Array.newInstance(componentType, i20);
                                System.arraycopy(iArr2, 0, r1, 0, i16);
                                iArr2 = r1;
                            }
                            iArr2[i16] = iArr;
                            iArr2 = iArr2;
                            attributeSet2 = attributeSet;
                            theme2 = theme;
                            i16 = i12;
                            z12 = z11;
                            depth2 = i11;
                            i15 = 0;
                            r02 = resources;
                        }
                    }
                    color = r92.getColor(i15, -65281);
                    if (!r92.hasValue(z12)) {
                    }
                    if (Build.VERSION.SDK_INT < 31) {
                    }
                    f11 = r92.getFloat(4, -1.0f);
                    r92.recycle();
                    attributeCount = attributeSet.getAttributeCount();
                    int[] iArr52 = new int[attributeCount];
                    i10 = i15;
                    int i182 = i10;
                    while (i10 < attributeCount) {
                    }
                    int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i182);
                    float f162 = 0.0f;
                    float f172 = 100.0f;
                    if (f11 < 0.0f) {
                    }
                    z10 = false;
                    if (f10 != 1.0f) {
                    }
                    int j102 = fe.b.j((int) ((Color.alpha(color) * f10) + 0.5f), 0, 255);
                    if (!z10) {
                    }
                    color = (16777215 & color) | (j102 << 24);
                    i12 = i16 + 1;
                    int i202 = 8;
                    if (i12 > iArr3.length) {
                    }
                    iArr3[i16] = color;
                    if (i12 > iArr2.length) {
                    }
                    iArr2[i16] = iArr;
                    iArr2 = iArr2;
                    attributeSet2 = attributeSet;
                    theme2 = theme;
                    i16 = i12;
                    z12 = z11;
                    depth2 = i11;
                    i15 = 0;
                    r02 = resources;
                } else {
                    r02 = resources;
                    attributeSet2 = attributeSet;
                    theme2 = theme;
                    z12 = z12;
                    depth2 = depth2;
                    i15 = 0;
                }
            }
            int[] iArr9 = new int[i16];
            int[][] iArr10 = new int[i16];
            System.arraycopy(iArr3, 0, iArr9, 0, i16);
            System.arraycopy(iArr2, 0, iArr10, 0, i16);
            return new ColorStateList(iArr10, iArr9);
        }
        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
    }
}
