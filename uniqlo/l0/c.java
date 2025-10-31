package l0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ComplexColorCompat.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Shader f21994a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f21995b;

    /* renamed from: c, reason: collision with root package name */
    public int f21996c;

    public c(Shader shader, ColorStateList colorStateList, int i10) {
        this.f21994a = shader;
        this.f21995b = colorStateList;
        this.f21996c = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x017e, code lost:
    
        if (r8.size() <= 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0180, code lost:
    
        r0 = new l0.e(r8, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0187, code lost:
    
        if (r0 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x018a, code lost:
    
        if (r19 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x018c, code lost:
    
        r0 = new l0.e(r5, r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0192, code lost:
    
        r0 = new l0.e(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0198, code lost:
    
        if (r11 == 1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x019b, code lost:
    
        if (r11 == 2) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x019d, code lost:
    
        r4 = r0.f22008a;
        r0 = r0.f22009b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01a3, code lost:
    
        if (r7 == 1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a5, code lost:
    
        if (r7 == 2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01a7, code lost:
    
        r1 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01af, code lost:
    
        r3 = new android.graphics.LinearGradient(r12, r26, r25, r15, r4, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0203, code lost:
    
        return new l0.c(r3, null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01aa, code lost:
    
        r1 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ad, code lost:
    
        r1 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01c0, code lost:
    
        r3 = new android.graphics.SweepGradient(r7, r9, r0.f22008a, r0.f22009b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01d5, code lost:
    
        if (r8 <= 0.0f) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01d7, code lost:
    
        r1 = r0.f22008a;
        r0 = r0.f22009b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01de, code lost:
    
        if (r7 == 1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01e1, code lost:
    
        if (r7 == 2) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01e3, code lost:
    
        r5 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01eb, code lost:
    
        r3 = new android.graphics.RadialGradient(r7, r9, r8, r1, r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01e6, code lost:
    
        r5 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01e9, code lost:
    
        r5 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x020b, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0186, code lost:
    
        r0 = null;
     */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c a(@NonNull Resources resources, int i10, Resources.Theme theme) {
        int next;
        int color;
        int color2;
        int color3;
        float f10;
        XmlResourceParser xml = resources.getXml(i10);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            String name = xml.getName();
            name.getClass();
            if (!name.equals("gradient")) {
                if (name.equals("selector")) {
                    ColorStateList b9 = b.b(resources, xml, asAttributeSet, theme);
                    return new c(null, b9, b9.getDefaultColor());
                }
                throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
            }
            String name2 = xml.getName();
            if (name2.equals("gradient")) {
                TypedArray g4 = k.g(resources, theme, asAttributeSet, a7.g.f352r);
                float c10 = k.c(g4, xml, "startX", 8, 0.0f);
                float c11 = k.c(g4, xml, "startY", 9, 0.0f);
                float c12 = k.c(g4, xml, "endX", 10, 0.0f);
                float c13 = k.c(g4, xml, "endY", 11, 0.0f);
                float c14 = k.c(g4, xml, "centerX", 3, 0.0f);
                float c15 = k.c(g4, xml, "centerY", 4, 0.0f);
                int d5 = k.d(g4, xml, "type", 2, 0);
                if (!k.f(xml, "startColor")) {
                    color = 0;
                } else {
                    color = g4.getColor(0, 0);
                }
                boolean f11 = k.f(xml, "centerColor");
                if (!k.f(xml, "centerColor")) {
                    color2 = 0;
                } else {
                    color2 = g4.getColor(7, 0);
                }
                if (!k.f(xml, "endColor")) {
                    color3 = 0;
                } else {
                    color3 = g4.getColor(1, 0);
                }
                int d10 = k.d(g4, xml, "tileMode", 6, 0);
                float c16 = k.c(g4, xml, "gradientRadius", 5, 0.0f);
                g4.recycle();
                int depth = xml.getDepth() + 1;
                ArrayList arrayList = new ArrayList(20);
                ArrayList arrayList2 = new ArrayList(20);
                while (true) {
                    int next2 = xml.next();
                    float f12 = c12;
                    if (next2 != 1) {
                        int depth2 = xml.getDepth();
                        f10 = c11;
                        if (depth2 < depth && next2 == 3) {
                            break;
                        }
                        if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                            TypedArray g10 = k.g(resources, theme, asAttributeSet, a7.g.f353s);
                            boolean hasValue = g10.hasValue(0);
                            boolean hasValue2 = g10.hasValue(1);
                            if (!hasValue || !hasValue2) {
                                break;
                            }
                            int color4 = g10.getColor(0, 0);
                            float f13 = g10.getFloat(1, 0.0f);
                            g10.recycle();
                            arrayList2.add(Integer.valueOf(color4));
                            arrayList.add(Float.valueOf(f13));
                        }
                        c12 = f12;
                        c11 = f10;
                    } else {
                        f10 = c11;
                        break;
                    }
                }
                throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public final boolean b() {
        ColorStateList colorStateList;
        if (this.f21994a == null && (colorStateList = this.f21995b) != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }
}
