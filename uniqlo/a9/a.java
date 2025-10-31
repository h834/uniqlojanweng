package a9;

import com.fastretailing.data.uqpay.entity.PayInformation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ut.o;
import ut.s;
import wq.b;

/* compiled from: UQPaySpaApi.kt */
@Metadata
/* loaded from: classes.dex */
public interface a {
    @o("{region}/api/native-app/v5/{locale}/uqpay/session")
    @NotNull
    b a(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @ut.a @NotNull PayInformation payInformation);
}
