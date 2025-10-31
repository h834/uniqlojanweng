package com.google.gson.internal.sql;

import java.sql.Timestamp;
import java.util.Date;
import jh.h;
import jh.w;
import jh.x;
import ph.c;

/* loaded from: classes2.dex */
public final class SqlTimestampTypeAdapter extends w<Timestamp> {

    /* renamed from: b, reason: collision with root package name */
    public static final x f10310b = new x() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // jh.x
        public final <T> w<T> b(h hVar, oh.a<T> aVar) {
            if (aVar.getRawType() == Timestamp.class) {
                hVar.getClass();
                return new SqlTimestampTypeAdapter(hVar.g(oh.a.get(Date.class)));
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final w<Date> f10311a;

    public SqlTimestampTypeAdapter(w wVar) {
        this.f10311a = wVar;
    }

    @Override // jh.w
    public final Timestamp a(ph.a aVar) {
        Date a10 = this.f10311a.a(aVar);
        if (a10 != null) {
            return new Timestamp(a10.getTime());
        }
        return null;
    }

    @Override // jh.w
    public final void b(c cVar, Timestamp timestamp) {
        this.f10311a.b(cVar, timestamp);
    }
}
