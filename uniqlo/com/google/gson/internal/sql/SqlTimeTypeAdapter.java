package com.google.gson.internal.sql;

import a0.f;
import com.google.gson.JsonSyntaxException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import jh.h;
import jh.w;
import jh.x;
import ph.b;
import ph.c;

/* loaded from: classes2.dex */
public final class SqlTimeTypeAdapter extends w<Time> {

    /* renamed from: b, reason: collision with root package name */
    public static final x f10308b = new x() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // jh.x
        public final <T> w<T> b(h hVar, oh.a<T> aVar) {
            if (aVar.getRawType() == Time.class) {
                return new SqlTimeTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f10309a = new SimpleDateFormat("hh:mm:ss a");

    @Override // jh.w
    public final Time a(ph.a aVar) {
        Time time;
        if (aVar.O0() == b.NULL) {
            aVar.K0();
            return null;
        }
        String M0 = aVar.M0();
        try {
            synchronized (this) {
                time = new Time(this.f10309a.parse(M0).getTime());
            }
            return time;
        } catch (ParseException e10) {
            StringBuilder o10 = f.o("Failed parsing '", M0, "' as SQL Time; at path ");
            o10.append(aVar.n0());
            throw new JsonSyntaxException(o10.toString(), e10);
        }
    }

    @Override // jh.w
    public final void b(c cVar, Time time) {
        String format;
        Time time2 = time;
        if (time2 == null) {
            cVar.m0();
            return;
        }
        synchronized (this) {
            format = this.f10309a.format((Date) time2);
        }
        cVar.G0(format);
    }
}
