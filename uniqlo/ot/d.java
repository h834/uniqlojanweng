package ot;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: HelpFormatter.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f26922a = System.getProperty("line.separator");

    /* renamed from: b, reason: collision with root package name */
    public final String f26923b = "-";

    /* renamed from: c, reason: collision with root package name */
    public final String f26924c = "--";

    /* renamed from: d, reason: collision with root package name */
    public final a f26925d = new a();

    /* compiled from: HelpFormatter.java */
    /* loaded from: classes2.dex */
    public static class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((e) obj).b().compareToIgnoreCase(((e) obj2).b());
        }
    }

    public static String a(int i10) {
        StringBuffer stringBuffer = new StringBuffer(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            stringBuffer.append(' ');
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(String str) {
        char charAt;
        char charAt2;
        int indexOf = str.indexOf(10, 0);
        int i10 = 74;
        if ((indexOf != -1 && indexOf <= 74) || ((indexOf = str.indexOf(9, 0)) != -1 && indexOf <= 74)) {
            return indexOf + 1;
        }
        if (74 >= str.length()) {
            return -1;
        }
        int i11 = 74;
        while (i11 >= 0 && (charAt2 = str.charAt(i11)) != ' ' && charAt2 != '\n' && charAt2 != '\r') {
            i11--;
        }
        while (i10 <= str.length() && (charAt = str.charAt(i10)) != ' ' && charAt != '\n' && charAt != '\r') {
            i10++;
        }
        if (i10 == str.length()) {
            return -1;
        }
        return i10;
    }

    public static String d(String str) {
        if (str != null && str.length() != 0) {
            int length = str.length();
            while (length > 0) {
                int i10 = length - 1;
                if (!Character.isWhitespace(str.charAt(i10))) {
                    break;
                }
                length = i10;
            }
            return str.substring(0, length);
        }
        return str;
    }

    public final void c(PrintWriter printWriter, g gVar) {
        boolean z10;
        boolean z11;
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 1;
        String a10 = a(1);
        String a11 = a(3);
        ArrayList arrayList = new ArrayList();
        gVar.getClass();
        ArrayList arrayList2 = new ArrayList(gVar.f26933a.values());
        Collections.sort(arrayList2, this.f26925d);
        Iterator it = arrayList2.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            e eVar = (e) it.next();
            StringBuffer stringBuffer2 = new StringBuffer(8);
            String str = eVar.f26926a;
            String str2 = eVar.f26927b;
            String str3 = this.f26924c;
            if (str == null) {
                stringBuffer2.append(a10);
                StringBuffer stringBuffer3 = new StringBuffer("   ");
                stringBuffer3.append(str3);
                stringBuffer2.append(stringBuffer3.toString());
                stringBuffer2.append(str2);
            } else {
                stringBuffer2.append(a10);
                stringBuffer2.append(this.f26923b);
                stringBuffer2.append(eVar.f26926a);
                if (str2 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    stringBuffer2.append(',');
                    stringBuffer2.append(str3);
                    stringBuffer2.append(str2);
                }
            }
            int i12 = eVar.f26929d;
            if (i12 <= 0 && i12 != -2) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                stringBuffer2.append(" <");
                stringBuffer2.append("arg");
                stringBuffer2.append(">");
            }
            arrayList.add(stringBuffer2);
            if (stringBuffer2.length() > i11) {
                i11 = stringBuffer2.length();
            }
        }
        Iterator it2 = arrayList2.iterator();
        int i13 = 0;
        while (it2.hasNext()) {
            e eVar2 = (e) it2.next();
            int i14 = i13 + 1;
            StringBuffer stringBuffer4 = new StringBuffer(arrayList.get(i13).toString());
            if (stringBuffer4.length() < i11) {
                stringBuffer4.append(a(i11 - stringBuffer4.length()));
            }
            stringBuffer4.append(a11);
            int i15 = i11 + 3;
            String str4 = eVar2.f26928c;
            if (str4 != null) {
                stringBuffer4.append(str4);
            }
            String stringBuffer5 = stringBuffer4.toString();
            int b9 = b(stringBuffer5);
            String str5 = this.f26922a;
            if (b9 == -1) {
                stringBuffer.append(d(stringBuffer5));
            } else {
                stringBuffer.append(d(stringBuffer5.substring(0, b9)));
                stringBuffer.append(str5);
                if (i15 >= 74) {
                    i15 = i10;
                }
                String a12 = a(i15);
                while (true) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append(a12);
                    stringBuffer6.append(stringBuffer5.substring(b9).trim());
                    stringBuffer5 = stringBuffer6.toString();
                    int b10 = b(stringBuffer5);
                    if (b10 == -1) {
                        break;
                    }
                    if (stringBuffer5.length() > 74 && b10 == i15 - 1) {
                        b9 = 74;
                    } else {
                        b9 = b10;
                    }
                    stringBuffer.append(d(stringBuffer5.substring(0, b9)));
                    stringBuffer.append(str5);
                }
                stringBuffer.append(stringBuffer5);
            }
            if (it2.hasNext()) {
                stringBuffer.append(str5);
            }
            i13 = i14;
            i10 = 1;
        }
        printWriter.println(stringBuffer.toString());
    }
}
