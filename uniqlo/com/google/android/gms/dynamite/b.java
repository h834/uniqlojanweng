package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class b implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0108a interfaceC0108a) {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        bVar.f8823a = interfaceC0108a.b(context, str);
        int i10 = 1;
        int a10 = interfaceC0108a.a(context, str, true);
        bVar.f8824b = a10;
        int i11 = bVar.f8823a;
        if (i11 == 0) {
            i11 = 0;
            if (a10 == 0) {
                i10 = 0;
                bVar.f8825c = i10;
                return bVar;
            }
        }
        if (i11 >= a10) {
            i10 = -1;
        }
        bVar.f8825c = i10;
        return bVar;
    }
}
