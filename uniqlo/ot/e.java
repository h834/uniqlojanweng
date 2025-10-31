package ot;

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: Option.java */
/* loaded from: classes2.dex */
public final class e implements Cloneable, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final String f26926a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26927b;

    /* renamed from: c, reason: collision with root package name */
    public final String f26928c;

    /* renamed from: d, reason: collision with root package name */
    public final int f26929d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f26930e = new ArrayList();

    public e(String str, String str2, String str3, boolean z10) {
        this.f26929d = -1;
        if (str.length() == 1) {
            char charAt = str.charAt(0);
            if (((Character.isJavaIdentifierPart(charAt) || charAt == ' ' || charAt == '?' || charAt == '@') ? 1 : 0) == 0) {
                StringBuffer stringBuffer = new StringBuffer("illegal option value '");
                stringBuffer.append(charAt);
                stringBuffer.append("'");
                throw new IllegalArgumentException(stringBuffer.toString());
            }
        } else {
            char[] charArray = str.toCharArray();
            while (r3 < charArray.length) {
                if (Character.isJavaIdentifierPart(charArray[r3])) {
                    r3++;
                } else {
                    StringBuffer stringBuffer2 = new StringBuffer("opt contains illegal character value '");
                    stringBuffer2.append(charArray[r3]);
                    stringBuffer2.append("'");
                    throw new IllegalArgumentException(stringBuffer2.toString());
                }
            }
        }
        this.f26926a = str;
        this.f26927b = str2;
        if (z10) {
            this.f26929d = 1;
        }
        this.f26928c = str3;
    }

    public final String b() {
        String str = this.f26926a;
        if (str == null) {
            return this.f26927b;
        }
        return str;
    }

    public final Object clone() {
        try {
            e eVar = (e) super.clone();
            eVar.f26930e = new ArrayList(this.f26930e);
            return eVar;
        } catch (CloneNotSupportedException e10) {
            StringBuffer stringBuffer = new StringBuffer("A CloneNotSupportedException was thrown: ");
            stringBuffer.append(e10.getMessage());
            throw new RuntimeException(stringBuffer.toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        String str = eVar.f26926a;
        String str2 = this.f26926a;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        String str3 = eVar.f26927b;
        String str4 = this.f26927b;
        if (str4 == null ? str3 == null : str4.equals(str3)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = 0;
        String str = this.f26926a;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        String str2 = this.f26927b;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return i12 + i11;
    }

    public final String toString() {
        boolean z10;
        StringBuffer stringBuffer = new StringBuffer("[ option: ");
        stringBuffer.append(this.f26926a);
        String str = this.f26927b;
        if (str != null) {
            stringBuffer.append(" ");
            stringBuffer.append(str);
        }
        stringBuffer.append(" ");
        boolean z11 = false;
        int i10 = this.f26929d;
        if (i10 <= 1 && i10 != -2) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            stringBuffer.append("[ARG...]");
        } else {
            if (i10 > 0 || i10 == -2) {
                z11 = true;
            }
            if (z11) {
                stringBuffer.append(" [ARG]");
            }
        }
        stringBuffer.append(" :: ");
        stringBuffer.append(this.f26928c);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }
}
