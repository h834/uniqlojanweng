package sa;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LogPrinter;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class m implements x {

    /* renamed from: b, reason: collision with root package name */
    public static final Uri f30664b;

    /* renamed from: a, reason: collision with root package name */
    public final LogPrinter f30665a = new LogPrinter(4, "GA/LogCatTransport");

    static {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("local");
        f30664b = builder.build();
    }

    @Override // sa.x
    public final void a(n nVar) {
        ArrayList arrayList = new ArrayList(nVar.f30672g.values());
        Collections.sort(arrayList, new l(0));
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String obj = ((p) arrayList.get(i10)).toString();
            if (!TextUtils.isEmpty(obj)) {
                if (sb2.length() != 0) {
                    sb2.append(", ");
                }
                sb2.append(obj);
            }
        }
        this.f30665a.println(sb2.toString());
    }

    @Override // sa.x
    public final Uri zzb() {
        return f30664b;
    }
}
