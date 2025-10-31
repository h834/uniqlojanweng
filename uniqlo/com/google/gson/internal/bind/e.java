package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import jh.h;
import jh.w;

/* compiled from: ReflectiveTypeAdapterFactory.java */
/* loaded from: classes2.dex */
public final class e extends ReflectiveTypeAdapterFactory.b {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f10296f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Method f10297g;
    public final /* synthetic */ boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w f10298i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f10299j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ oh.a f10300k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f10301l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f10302m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, Field field, boolean z10, boolean z11, boolean z12, Method method, boolean z13, w wVar, h hVar, oh.a aVar, boolean z14, boolean z15) {
        super(str, field, z10, z11);
        this.f10296f = z12;
        this.f10297g = method;
        this.h = z13;
        this.f10298i = wVar;
        this.f10299j = hVar;
        this.f10300k = aVar;
        this.f10301l = z14;
        this.f10302m = z15;
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
    public final void a(ph.a aVar, int i10, Object[] objArr) {
        Object a10 = this.f10298i.a(aVar);
        if (a10 == null && this.f10301l) {
            throw new JsonParseException("null is not allowed as value for record component '" + this.f10225c + "' of primitive type; at path " + aVar.i0());
        }
        objArr[i10] = a10;
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
    public final void b(ph.a aVar, Object obj) {
        Object a10 = this.f10298i.a(aVar);
        if (a10 != null || !this.f10301l) {
            boolean z10 = this.f10296f;
            Field field = this.f10224b;
            if (z10) {
                ReflectiveTypeAdapterFactory.a(obj, field);
            } else if (this.f10302m) {
                throw new JsonIOException(a0.a.k("Cannot set value of 'static final' ", nh.a.d(field, false)));
            }
            field.set(obj, a10);
        }
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
    public final void c(ph.c cVar, Object obj) {
        Object obj2;
        if (!this.f10226d) {
            return;
        }
        boolean z10 = this.f10296f;
        Field field = this.f10224b;
        Method method = this.f10297g;
        if (z10) {
            if (method == null) {
                ReflectiveTypeAdapterFactory.a(obj, field);
            } else {
                ReflectiveTypeAdapterFactory.a(obj, method);
            }
        }
        if (method != null) {
            try {
                obj2 = method.invoke(obj, new Object[0]);
            } catch (InvocationTargetException e10) {
                throw new JsonIOException(a0.f.i("Accessor ", nh.a.d(method, false), " threw exception"), e10.getCause());
            }
        } else {
            obj2 = field.get(obj);
        }
        if (obj2 == obj) {
            return;
        }
        cVar.h0(this.f10223a);
        boolean z11 = this.h;
        w wVar = this.f10298i;
        if (!z11) {
            wVar = new g(this.f10299j, wVar, this.f10300k.getType());
        }
        wVar.b(cVar, obj2);
    }
}
