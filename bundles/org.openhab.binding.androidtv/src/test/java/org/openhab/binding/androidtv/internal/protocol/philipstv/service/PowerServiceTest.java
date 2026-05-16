/*
 * Copyright (c) 2010-2026 Contributors to the openHAB project
 *
 * See the NOTICE file(s) distributed with this work for additional
 * information.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0
 *
 * SPDX-License-Identifier: EPL-2.0
 */
package org.openhab.binding.androidtv.internal.protocol.philipstv.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.openhab.binding.androidtv.internal.protocol.philipstv.ConnectionManager;
import org.openhab.binding.androidtv.internal.protocol.philipstv.PhilipsTVConnectionManager;
import org.openhab.core.thing.ThingStatus;
import org.openhab.core.thing.ThingStatusDetail;
import org.openhab.core.types.RefreshType;

@ExtendWith(MockitoExtension.class)
@NonNullByDefault
public class PowerServiceTest {

    private @Mock @NonNullByDefault({}) PhilipsTVConnectionManager handler;
    private @Mock @NonNullByDefault({}) ConnectionManager connectionManager;

    @Test
    public void testRefreshAvoidsRecursivePowerRefresh() throws Exception {
        when(handler.getMacAddress()).thenReturn("");
        when(connectionManager.doHttpsGet(any())).thenReturn("{\"powerstate\":\"On\"}");

        PowerService powerService = new PowerService(handler, connectionManager);
        powerService.handleCommand("power", RefreshType.REFRESH);

        verify(handler).postUpdateThing(eq(ThingStatus.ONLINE), eq(ThingStatusDetail.NONE), eq("online.online"),
                eq(false));
    }
}
