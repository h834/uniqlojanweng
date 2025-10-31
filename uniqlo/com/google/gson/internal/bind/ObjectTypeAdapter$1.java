package com.google.gson.internal.bind;

import jh.h;
import jh.t;
import jh.u;
import jh.w;
import jh.x;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class ObjectTypeAdapter$1 implements x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f10216a;

    public ObjectTypeAdapter$1(t tVar) {
        this.f10216a = tVar;
    }

    @Override // jh.x
    public final <T> w<T> b(h hVar, oh.a<T> aVar) {
        if (aVar.getRawType() == Object.class) {
            return new d(hVar, this.f10216a);
        }
        return null;
    }
}
