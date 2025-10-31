package com.google.gson.internal.sql;

import a0.f;
import com.google.gson.JsonSyntaxException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import jh.h;
import jh.w;
import jh.x;
import ph.b;
import ph.c;

/* loaded from: classes2.dex */
public final class SqlDateTypeAdapter extends w<Date> {

    /* renamed from: b, reason: collision with root package name */
    public static final x f10306b = new x() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // jh.x
        public final <T> w<T> b(h hVar, oh.a<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f10307a = new SimpleDateFormat("MMM d, yyyy");

    @Override // jh.w
    public final Date a(ph.a aVar) {
        java.util.Date parse;
        if (aVar.O0() == b.NULL) {
            aVar.K0();
            return null;
        }
        String M0 = aVar.M0();
        try {
            synchronized (this) {
                parse = this.f10307a.parse(M0);
            }
            return new Date(parse.getTime());
        } catch (ParseException e10) {
            StringBuilder o10 = f.o("Failed parsing '", M0, "' as SQL Date; at path ");
            o10.append(aVar.n0());
            throw new JsonSyntaxException(o10.toString(), e10);
        }
    }

    @Override // jh.w
    public final void b(c cVar, Date date) {
        String format;
        Date date2 = date;
        if (date2 == null) {
            cVar.m0();
            return;
        }
        synchronized (this) {
            format = this.f10307a.format((java.util.Date) date2);
        }
        cVar.G0(format);
    }
}
