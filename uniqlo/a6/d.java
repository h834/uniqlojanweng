package a6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import x5.m;

/* compiled from: AnimatableIntegerValue.java */
/* loaded from: classes.dex */
public final class d extends be.a {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f323c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i10, ArrayList arrayList) {
        super(arrayList);
        this.f323c = i10;
    }

    @Override // a6.h
    public final x5.a b() {
        int i10 = this.f323c;
        Collection collection = this.f6727b;
        switch (i10) {
            case 0:
                return new x5.e((List) collection);
            default:
                return new m((List) collection);
        }
    }
}
