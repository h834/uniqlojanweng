package androidx.work;

import androidx.work.c;
import g5.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OverwritingInputMerger.kt */
@Metadata
/* loaded from: classes.dex */
public final class OverwritingInputMerger extends h {
    @Override // g5.h
    @NotNull
    public final c a(@NotNull ArrayList inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        c.a aVar = new c.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = inputs.iterator();
        while (it.hasNext()) {
            Map unmodifiableMap = Collections.unmodifiableMap(((c) it.next()).f5991a);
            Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "input.keyValueMap");
            linkedHashMap.putAll(unmodifiableMap);
        }
        aVar.a(linkedHashMap);
        c cVar = new c(aVar.f5992a);
        c.b(cVar);
        Intrinsics.checkNotNullExpressionValue(cVar, "output.build()");
        return cVar;
    }
}
