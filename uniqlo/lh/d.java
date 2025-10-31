package lh;

import com.google.gson.JsonIOException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConstructorConstructor.java */
/* loaded from: classes2.dex */
public final class d implements m, yq.k {

    /* renamed from: a, reason: collision with root package name */
    public String f22458a;

    public /* synthetic */ d() {
    }

    @Override // yq.k
    public boolean test(Object obj) {
        return Intrinsics.a(((Pair) obj).f21784a, this.f22458a);
    }

    @Override // lh.m
    public Object w() {
        throw new JsonIOException(this.f22458a);
    }

    public /* synthetic */ d(String str) {
        this.f22458a = str;
    }
}
