package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import jh.h;
import jh.w;
import jh.x;
import lh.j;

/* loaded from: classes2.dex */
public final class DateTypeAdapter extends w<Date> {

    /* renamed from: b, reason: collision with root package name */
    public static final x f10206b = new x() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // jh.x
        public final <T> w<T> b(h hVar, oh.a<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f10207a;

    public DateTypeAdapter() {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        this.f10207a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (j.f22464a >= 9) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    @Override // jh.w
    public final Date a(ph.a aVar) {
        Date b9;
        if (aVar.O0() == ph.b.NULL) {
            aVar.K0();
            return null;
        }
        String M0 = aVar.M0();
        synchronized (this.f10207a) {
            Iterator it = this.f10207a.iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                        b9 = ((DateFormat) it.next()).parse(M0);
                        break;
                    } catch (ParseException unused) {
                    }
                } else {
                    try {
                        b9 = mh.a.b(M0, new ParsePosition(0));
                        break;
                    } catch (ParseException e10) {
                        StringBuilder o10 = a0.f.o("Failed parsing '", M0, "' as Date; at path ");
                        o10.append(aVar.n0());
                        throw new JsonSyntaxException(o10.toString(), e10);
                    }
                }
            }
        }
        return b9;
    }

    @Override // jh.w
    public final void b(ph.c cVar, Date date) {
        String format;
        Date date2 = date;
        if (date2 == null) {
            cVar.m0();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f10207a.get(0);
        synchronized (this.f10207a) {
            format = dateFormat.format(date2);
        }
        cVar.G0(format);
    }
}
