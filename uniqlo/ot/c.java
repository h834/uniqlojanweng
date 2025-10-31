package ot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import org.apache.commons.cli.AlreadySelectedException;
import org.apache.commons.cli.MissingArgumentException;
import org.apache.commons.cli.MissingOptionException;
import org.apache.commons.cli.UnrecognizedOptionException;

/* compiled from: GnuParser.java */
/* loaded from: classes2.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public a f26919a;

    /* renamed from: b, reason: collision with root package name */
    public g f26920b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f26921c;

    /* JADX WARN: Removed duplicated region for block: B:117:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca A[LOOP:2: B:17:0x00ca->B:19:0x00ce, LOOP_START, PHI: r2
      0x00ca: PHI (r2v36 int) = (r2v1 int), (r2v37 int) binds: [B:16:0x00c8, B:19:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d4 A[SYNTHETIC] */
    @Override // ot.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a a(g gVar, String[] strArr) {
        e eVar;
        boolean z10;
        String[] strArr2;
        gVar.getClass();
        Iterator it = new ArrayList(gVar.f26933a.values()).iterator();
        while (it.hasNext()) {
            ((e) it.next()).f26930e.clear();
        }
        this.f26920b = gVar;
        this.f26921c = new ArrayList(gVar.f26935c);
        this.f26919a = new a();
        if (strArr == null) {
            strArr = new String[0];
        }
        g gVar2 = this.f26920b;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        boolean z11 = false;
        while (i10 < strArr.length) {
            String str = strArr[i10];
            if ("--".equals(str)) {
                arrayList.add("--");
            } else {
                if ("-".equals(str)) {
                    arrayList.add("-");
                } else if (str.startsWith("-")) {
                    String N = a7.g.N(str);
                    if (gVar2.b(N)) {
                        arrayList.add(str);
                    } else if (N.indexOf(61) != -1 && gVar2.b(N.substring(0, N.indexOf(61)))) {
                        arrayList.add(str.substring(0, str.indexOf(61)));
                        arrayList.add(str.substring(str.indexOf(61) + 1));
                    } else if (gVar2.b(str.substring(0, 2))) {
                        arrayList.add(str.substring(0, 2));
                        arrayList.add(str.substring(2));
                    } else {
                        arrayList.add(str);
                    }
                } else {
                    arrayList.add(str);
                }
                if (!z11) {
                    while (true) {
                        i10++;
                        if (i10 < strArr.length) {
                            arrayList.add(strArr[i10]);
                        }
                    }
                }
                i10++;
            }
            z11 = true;
            if (!z11) {
            }
            i10++;
        }
        ListIterator listIterator = Arrays.asList((String[]) arrayList.toArray(new String[arrayList.size()])).listIterator();
        boolean z12 = false;
        while (listIterator.hasNext()) {
            String str2 = (String) listIterator.next();
            if (!"--".equals(str2) && !"-".equals(str2)) {
                if (str2.startsWith("-")) {
                    if (!this.f26920b.b(str2)) {
                        this.f26919a.f26917a.add(str2);
                    } else if (this.f26920b.b(str2)) {
                        g gVar3 = this.f26920b;
                        gVar3.getClass();
                        String N2 = a7.g.N(str2);
                        HashMap hashMap = gVar3.f26933a;
                        if (hashMap.containsKey(N2)) {
                            eVar = (e) hashMap.get(N2);
                        } else {
                            eVar = (e) gVar3.f26934b.get(N2);
                        }
                        e eVar2 = (e) eVar.clone();
                        if (((f) this.f26920b.f26936d.get(eVar2.b())) != null) {
                            f fVar = (f) this.f26920b.f26936d.get(eVar2.b());
                            fVar.getClass();
                            String str3 = fVar.f26932b;
                            String str4 = eVar2.f26926a;
                            if (str3 != null && !str3.equals(str4)) {
                                throw new AlreadySelectedException(fVar, eVar2);
                            }
                            fVar.f26932b = str4;
                        }
                        int i11 = eVar2.f26929d;
                        if (i11 <= 0 && i11 != -2) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            while (true) {
                                if (!listIterator.hasNext()) {
                                    break;
                                }
                                String str5 = (String) listIterator.next();
                                if (this.f26920b.b(str5) && str5.startsWith("-")) {
                                    listIterator.previous();
                                    break;
                                }
                                try {
                                    if (str5.startsWith("\"")) {
                                        str5 = str5.substring(1, str5.length());
                                    }
                                    if (str5.endsWith("\"")) {
                                        str5 = str5.substring(0, str5.length() - 1);
                                    }
                                    if (i11 != -1) {
                                        if (i11 > 0 && eVar2.f26930e.size() > i11 - 1) {
                                            throw new RuntimeException("Cannot add value, list full.");
                                        }
                                        eVar2.f26930e.add(str5);
                                    } else {
                                        throw new RuntimeException("NO_ARGS_ALLOWED");
                                    }
                                } catch (RuntimeException unused) {
                                    listIterator.previous();
                                    if (eVar2.f26930e.isEmpty()) {
                                        strArr2 = null;
                                    } else {
                                        ArrayList arrayList2 = eVar2.f26930e;
                                        strArr2 = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                                    }
                                    if (strArr2 == null) {
                                        throw new MissingArgumentException(eVar2);
                                    }
                                    this.f26919a.f26918b.add(eVar2);
                                    if (z12) {
                                    }
                                }
                            }
                        }
                        this.f26919a.f26918b.add(eVar2);
                        if (z12) {
                            while (listIterator.hasNext()) {
                                String str6 = (String) listIterator.next();
                                if (!"--".equals(str6)) {
                                    this.f26919a.f26917a.add(str6);
                                }
                            }
                        }
                    } else {
                        throw new UnrecognizedOptionException("Unrecognized option: ".concat(str2));
                    }
                } else {
                    this.f26919a.f26917a.add(str2);
                }
            }
            z12 = true;
            if (z12) {
            }
        }
        if (this.f26921c.isEmpty()) {
            return this.f26919a;
        }
        throw new MissingOptionException(this.f26921c);
    }
}
